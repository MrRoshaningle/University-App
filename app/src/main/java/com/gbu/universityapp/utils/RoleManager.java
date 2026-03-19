package com.gbu.universityapp.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gbu.universityapp.ui.AdminDashboardActivity;
import com.gbu.universityapp.ui.FacultyDashboardActivity;
import com.gbu.universityapp.ui.StudentDashboardActivity;

public final class RoleManager {

    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_FACULTY = "faculty";
    public static final String ROLE_STUDENT = "student";

    private RoleManager() {
    }

    public static boolean isValidRole(@Nullable String role) {
        return ROLE_ADMIN.equalsIgnoreCase(role)
                || ROLE_FACULTY.equalsIgnoreCase(role)
                || ROLE_STUDENT.equalsIgnoreCase(role);
    }

    @Nullable
    public static Intent resolveDashboardIntent(@NonNull Context context, @Nullable String role) {
        if (TextUtils.isEmpty(role)) {
            return null;
        }
        if (ROLE_ADMIN.equalsIgnoreCase(role)) {
            return new Intent(context, AdminDashboardActivity.class);
        }
        if (ROLE_FACULTY.equalsIgnoreCase(role)) {
            return new Intent(context, FacultyDashboardActivity.class);
        }
        if (ROLE_STUDENT.equalsIgnoreCase(role)) {
            return new Intent(context, StudentDashboardActivity.class);
        }
        return null;
    }
}
