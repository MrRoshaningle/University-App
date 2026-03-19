package com.gbu.universityapp.repository;

import com.gbu.universityapp.model.AppNotification;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class NotificationRepository {
    private final CollectionReference notificationRef = FirebaseFirestore.getInstance().collection("notifications");

    public Task<Void> sendNotification(AppNotification notification) {
        String id = notification.getId() == null
                ? notificationRef.document().getId()
                : notification.getId();
        return notificationRef.document(id).set(notification);
    }

    public Task<QuerySnapshot> getNotificationsForRole(String role) {
        return notificationRef.whereIn("targetRole", java.util.Arrays.asList("all", role)).get();
    }
}
