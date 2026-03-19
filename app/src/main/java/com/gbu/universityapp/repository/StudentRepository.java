package com.gbu.universityapp.repository;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class StudentRepository {
    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    public Task<QuerySnapshot> getEnrolledSubjects(String studentId) {
        return firestore.collection("enrollments")
                .whereEqualTo("studentId", studentId)
                .get();
    }

    public Task<QuerySnapshot> getAnnouncements() {
        return firestore.collection("announcements").orderBy("createdAt").get();
    }

    public Task<QuerySnapshot> getNotes(String studentDepartment) {
        return firestore.collection("notes")
                .whereEqualTo("department", studentDepartment)
                .get();
    }
}
