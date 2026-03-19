package com.gbu.universityapp.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gbu.universityapp.R;
import com.gbu.universityapp.viewmodel.StudentViewModel;

import java.util.ArrayList;
import java.util.List;

public class StudentDashboardActivity extends AppCompatActivity {
    private StudentViewModel viewModel;
    private final List<String> dashboardItems = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        TextView tvProfile = findViewById(R.id.tvProfile);
        RecyclerView rvContent = findViewById(R.id.rvStudentContent);

        rvContent.setLayoutManager(new LinearLayoutManager(this));
        SimpleTextAdapter adapter = new SimpleTextAdapter(dashboardItems);
        rvContent.setAdapter(adapter);

        tvProfile.setText("Profile: Gautam Buddha University Student");

        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);
        viewModel.getEnrolledSubjects().observe(this, subjects -> {
            dashboardItems.clear();
            dashboardItems.add("Enrolled Subjects");
            dashboardItems.addAll(subjects);
            adapter.notifyDataSetChanged();
        });
        viewModel.getAnnouncements().observe(this, announcements -> {
            dashboardItems.add("Announcements");
            dashboardItems.addAll(announcements);
            adapter.notifyDataSetChanged();
        });

        viewModel.loadEnrolledSubjects("student_user");
        viewModel.loadAnnouncements();
        viewModel.loadNotifications();
    }
}
