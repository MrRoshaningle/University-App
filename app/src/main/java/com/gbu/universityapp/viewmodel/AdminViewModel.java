package com.gbu.universityapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gbu.universityapp.model.AppNotification;
import com.gbu.universityapp.model.User;
import com.gbu.universityapp.repository.AdminRepository;
import com.gbu.universityapp.repository.NotificationRepository;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class AdminViewModel extends ViewModel {
    private final AdminRepository adminRepository = new AdminRepository();
    private final NotificationRepository notificationRepository = new NotificationRepository();

    private final MutableLiveData<List<User>> usersLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> stateLiveData = new MutableLiveData<>();

    public LiveData<List<User>> getUsersLiveData() {
        return usersLiveData;
    }

    public LiveData<String> getStateLiveData() {
        return stateLiveData;
    }

    public void loadUsers() {
        adminRepository.fetchAllUsers().addOnSuccessListener(snapshot -> {
            List<User> users = new ArrayList<>();
            for (QueryDocumentSnapshot doc : snapshot) {
                User user = doc.toObject(User.class);
                user.setId(doc.getId());
                users.add(user);
            }
            usersLiveData.postValue(users);
        }).addOnFailureListener(e -> stateLiveData.postValue(e.getMessage()));
    }

    public void assignRole(String userId, String role) {
        adminRepository.assignRole(userId, role)
                .addOnSuccessListener(unused -> stateLiveData.postValue("Role updated"))
                .addOnFailureListener(e -> stateLiveData.postValue(e.getMessage()));
    }

    public void removeUser(String userId) {
        adminRepository.removeUser(userId)
                .addOnSuccessListener(unused -> stateLiveData.postValue("User removed"))
                .addOnFailureListener(e -> stateLiveData.postValue(e.getMessage()));
    }

    public void sendNotificationToAll(String message, String senderId) {
        AppNotification notification = new AppNotification(null, message, "all", senderId, System.currentTimeMillis());
        notificationRepository.sendNotification(notification)
                .addOnSuccessListener(unused -> stateLiveData.postValue("Notification sent"))
                .addOnFailureListener(e -> stateLiveData.postValue(e.getMessage()));
    }
}
