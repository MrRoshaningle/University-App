package com.gbu.universityapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.gbu.universityapp.repository.AuthRepository;
import com.gbu.universityapp.utils.RoleManager;

public class RoleCheckActivity extends AppCompatActivity {
    private final AuthRepository authRepository = new AuthRepository();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (authRepository.getCurrentUser() == null) {
            navigateToLogin();
            return;
        }

        authRepository.getCurrentUserProfile().addOnSuccessListener(snapshot -> {
            String role = snapshot.getString("role");
            Intent dashboardIntent = RoleManager.resolveDashboardIntent(this, role);
            if (dashboardIntent == null) {
                Toast.makeText(this, "Invalid role. Contact admin.", Toast.LENGTH_LONG).show();
                authRepository.logout();
                navigateToLogin();
                return;
            }
            startActivity(dashboardIntent);
            finish();
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Unable to load role", Toast.LENGTH_SHORT).show();
            navigateToLogin();
        });
    }

    private void navigateToLogin() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
