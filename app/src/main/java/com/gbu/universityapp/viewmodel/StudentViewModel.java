package com.gbu.universityapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gbu.universityapp.model.AppNotification;
import com.gbu.universityapp.repository.NotificationRepository;
import com.gbu.universityapp.repository.StudentRepository;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class StudentViewModel extends ViewModel {
    private final StudentRepository studentRepository = new StudentRepository();
    private final NotificationRepository notificationRepository = new NotificationRepository();

    private final MutableLiveData<List<String>> enrolledSubjects = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<String>> announcements = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<AppNotification>> notifications = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> status = new MutableLiveData<>();

    public LiveData<List<String>> getEnrolledSubjects() {
        return enrolledSubjects;
    }

    public LiveData<List<String>> getAnnouncements() {
        return announcements;
    }

    public LiveData<List<AppNotification>> getNotifications() {
        return notifications;
    }

    public LiveData<String> getStatus() {
        return status;
    }

    public void loadEnrolledSubjects(String studentId) {
        studentRepository.getEnrolledSubjects(studentId).addOnSuccessListener(snapshot -> {
            List<String> subjects = new ArrayList<>();
            for (QueryDocumentSnapshot documentSnapshot : snapshot) {
                String subjectName = documentSnapshot.getString("subjectName");
                if (subjectName != null) {
                    subjects.add(subjectName);
                }
            }
            enrolledSubjects.postValue(subjects);
        }).addOnFailureListener(e -> status.postValue(e.getMessage()));
    }

    public void loadAnnouncements() {
        studentRepository.getAnnouncements().addOnSuccessListener(snapshot -> {
            List<String> items = new ArrayList<>();
            for (QueryDocumentSnapshot doc : snapshot) {
                String title = doc.getString("title");
                String message = doc.getString("message");
                items.add((title == null ? "Announcement" : title) + ": " + (message == null ? "" : message));
            }
            announcements.postValue(items);
        }).addOnFailureListener(e -> status.postValue(e.getMessage()));
    }

    public void loadNotifications() {
        notificationRepository.getNotificationsForRole("student").addOnSuccessListener(snapshot -> {
            List<AppNotification> items = new ArrayList<>();
            for (QueryDocumentSnapshot doc : snapshot) {
                items.add(doc.toObject(AppNotification.class));
            }
            notifications.postValue(items);
        }).addOnFailureListener(e -> status.postValue(e.getMessage()));
    }
}
