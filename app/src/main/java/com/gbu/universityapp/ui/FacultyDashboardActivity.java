package com.gbu.universityapp.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gbu.universityapp.R;
import com.gbu.universityapp.model.User;
import com.gbu.universityapp.viewmodel.FacultyViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class FacultyDashboardActivity extends AppCompatActivity {
    private FacultyViewModel viewModel;
    private final List<User> students = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_dashboard);

        RecyclerView rvStudents = findViewById(R.id.rvStudents);
        FloatingActionButton fabAnnouncement = findViewById(R.id.fabAnnouncement);
        FloatingActionButton fabNotify = findViewById(R.id.fabNotifyStudents);

        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        SimpleUserAdapter adapter = new SimpleUserAdapter(students);
        rvStudents.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(FacultyViewModel.class);
        viewModel.getStudentsLiveData().observe(this, userList -> {
            students.clear();
            students.addAll(userList);
            adapter.notifyDataSetChanged();
        });
        viewModel.getStatusLiveData().observe(this, msg -> Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        fabAnnouncement.setOnClickListener(v -> viewModel.postAnnouncement(
                "Faculty Notice",
                "Class test scheduled on Monday",
                "faculty_user"
        ));
        fabNotify.setOnClickListener(v -> viewModel.notifyStudents("Please check new notes", "faculty_user"));

        viewModel.loadStudents("CSE");
    }
}
