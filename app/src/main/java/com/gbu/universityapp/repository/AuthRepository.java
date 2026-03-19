package com.gbu.universityapp.repository;

import androidx.annotation.NonNull;

import com.gbu.universityapp.model.User;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class AuthRepository {
    private final FirebaseAuth auth;
    private final FirebaseFirestore firestore;

    public AuthRepository() {
        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();
    }

    public Task<AuthResult> login(String email, String password) {
        return auth.signInWithEmailAndPassword(email, password);
    }

    public Task<AuthResult> signUp(String email, String password) {
        return auth.createUserWithEmailAndPassword(email, password);
    }

    public Task<Void> saveUser(@NonNull User user) {
        return firestore.collection("users").document(user.getId()).set(user);
    }

    public Task<DocumentSnapshot> getCurrentUserProfile() {
        FirebaseUser user = auth.getCurrentUser();
        if (user == null) {
            return com.google.android.gms.tasks.Tasks.forException(new IllegalStateException("User not logged in"));
        }
        return firestore.collection("users").document(user.getUid()).get();
    }

    public FirebaseUser getCurrentUser() {
        return auth.getCurrentUser();
    }

    public void logout() {
        auth.signOut();
    }
}
