package com.example.practice;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Feedback;

import java.util.List;

public class AdminFeedbackActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AdminFeedbackAdapter adapter;
    private List<Feedback> feedbackList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_feedback);

        recyclerView = findViewById(R.id.recyclerViewAdminFeedback);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);

        loadFeedbacks();
    }

    private void loadFeedbacks() {
        feedbackList = dbHelper.getAllFeedbacks();
        
        adapter = new AdminFeedbackAdapter(this, feedbackList, feedback -> {
            showModerateDialog(feedback);
        });
        
        recyclerView.setAdapter(adapter);
    }

    private void showModerateDialog(Feedback feedback) {
        String[] statuses = {"Approved", "Flagged", "Deleted"};
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Moderate Feedback");
        
        builder.setItems(statuses, (dialog, which) -> {
            String newStatus = statuses[which];
            if (!newStatus.equals(feedback.getModerationStatus())) {
                dbHelper.updateFeedbackStatus(feedback.getId(), newStatus);
                Toast.makeText(AdminFeedbackActivity.this, "Feedback " + newStatus, Toast.LENGTH_SHORT).show();
                loadFeedbacks(); // Refresh list
            }
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
