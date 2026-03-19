package com.gbu.universityapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gbu.universityapp.model.Announcement;
import com.gbu.universityapp.model.AppNotification;
import com.gbu.universityapp.model.Subject;
import com.gbu.universityapp.model.User;
import com.gbu.universityapp.repository.FacultyRepository;
import com.gbu.universityapp.repository.NotificationRepository;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class FacultyViewModel extends ViewModel {
    private final FacultyRepository facultyRepository = new FacultyRepository();
    private final NotificationRepository notificationRepository = new NotificationRepository();

    private final MutableLiveData<List<Subject>> subjectsLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<User>> studentsLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> statusLiveData = new MutableLiveData<>();

    public LiveData<List<Subject>> getSubjectsLiveData() {
        return subjectsLiveData;
    }

    public LiveData<List<User>> getStudentsLiveData() {
        return studentsLiveData;
    }

    public LiveData<String> getStatusLiveData() {
        return statusLiveData;
    }

    public void loadSubjects(String facultyId) {
        facultyRepository.getAssignedSubjects(facultyId).addOnSuccessListener(snapshot -> {
            List<Subject> subjects = new ArrayList<>();
            for (QueryDocumentSnapshot doc : snapshot) {
                subjects.add(doc.toObject(Subject.class));
            }
            subjectsLiveData.postValue(subjects);
        }).addOnFailureListener(e -> statusLiveData.postValue(e.getMessage()));
    }

    public void loadStudents(String department) {
        facultyRepository.getStudentList(department).addOnSuccessListener(snapshot -> {
            List<User> students = new ArrayList<>();
            for (QueryDocumentSnapshot doc : snapshot) {
                User student = doc.toObject(User.class);
                student.setId(doc.getId());
                students.add(student);
            }
            studentsLiveData.postValue(students);
        }).addOnFailureListener(e -> statusLiveData.postValue(e.getMessage()));
    }

    public void postAnnouncement(String title, String message, String facultyId) {
        Announcement announcement = new Announcement(null, title, message, facultyId, System.currentTimeMillis());
        facultyRepository.postAnnouncement(announcement)
                .addOnSuccessListener(unused -> statusLiveData.postValue("Announcement posted"))
                .addOnFailureListener(e -> statusLiveData.postValue(e.getMessage()));
    }

    public void notifyStudents(String message, String facultyId) {
        AppNotification notification = new AppNotification(null, message, "student", facultyId, System.currentTimeMillis());
        notificationRepository.sendNotification(notification)
                .addOnSuccessListener(unused -> statusLiveData.postValue("Students notified"))
                .addOnFailureListener(e -> statusLiveData.postValue(e.getMessage()));
    }
}
