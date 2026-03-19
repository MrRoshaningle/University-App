package com.gbu.universityapp.ui;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gbu.universityapp.R;
import com.gbu.universityapp.model.User;
import com.gbu.universityapp.viewmodel.AdminViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardActivity extends AppCompatActivity {
    private AdminViewModel viewModel;
    private final List<User> users = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        RecyclerView rvUsers = findViewById(R.id.rvUsers);
        TextView tvSummary = findViewById(R.id.tvSummary);
        FloatingActionButton fabNotify = findViewById(R.id.fabNotifyAll);

        rvUsers.setLayoutManager(new LinearLayoutManager(this));
        SimpleUserAdapter adapter = new SimpleUserAdapter(users);
        rvUsers.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(AdminViewModel.class);
        viewModel.getUsersLiveData().observe(this, userList -> {
            users.clear();
            users.addAll(userList);
            adapter.notifyDataSetChanged();

            long students = userList.stream().filter(u -> "student".equalsIgnoreCase(u.getRole())).count();
            long faculty = userList.stream().filter(u -> "faculty".equalsIgnoreCase(u.getRole())).count();
            tvSummary.setText("Total Users: " + userList.size() + " | Students: " + students + " | Faculty: " + faculty);
        });
        viewModel.getStateLiveData().observe(this, msg -> Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        fabNotify.setOnClickListener(v -> viewModel.sendNotificationToAll("Admin update for all users", "admin"));

        viewModel.loadUsers();
    }
}
