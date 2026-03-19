package com.gbu.universityapp.repository;

import com.gbu.universityapp.model.Announcement;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class FacultyRepository {
    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    public Task<QuerySnapshot> getAssignedSubjects(String facultyId) {
        return firestore.collection("subjects").whereEqualTo("facultyId", facultyId).get();
    }

    public Task<QuerySnapshot> getStudentList(String department) {
        return firestore.collection("users")
                .whereEqualTo("role", "student")
                .whereEqualTo("department", department)
                .get();
    }

    public Task<Void> postAnnouncement(Announcement announcement) {
        CollectionReference ref = firestore.collection("announcements");
        String id = announcement.getId() == null ? ref.document().getId() : announcement.getId();
        return ref.document(id).set(announcement);
    }
}
