package com.gbu.universityapp.repository;

import com.gbu.universityapp.model.User;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.HashMap;
import java.util.Map;

public class AdminRepository {
    private final CollectionReference usersRef = FirebaseFirestore.getInstance().collection("users");

    public Task<QuerySnapshot> fetchAllUsers() {
        return usersRef.get();
    }

    public Task<Void> removeUser(String userId) {
        return usersRef.document(userId).delete();
    }

    public Task<Void> assignRole(String userId, String role) {
        Map<String, Object> updateMap = new HashMap<>();
        updateMap.put("role", role);
        return usersRef.document(userId).update(updateMap);
    }

    public Task<Void> addUser(User user) {
        return usersRef.document(user.getId()).set(user);
    }
}
