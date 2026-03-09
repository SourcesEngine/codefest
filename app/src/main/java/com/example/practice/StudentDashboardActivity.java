package com.example.practice;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.User;

public class StudentDashboardActivity extends AppCompatActivity {

    private TextView tvWelcomeStudent, tvWalletBalance;
    private Button btnOrderFood, btnLogout;
    private DatabaseHelper dbHelper;
    private int currentUserId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        dbHelper = new DatabaseHelper(this);

        tvWelcomeStudent = findViewById(R.id.tvWelcomeStudent);
        tvWalletBalance = findViewById(R.id.tvWalletBalance);
        btnOrderFood = findViewById(R.id.btnOrderFood);
        btnLogout = findViewById(R.id.btnLogout);

        // Retrieve user ID from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("CanteenAppPrefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getInt("USER_ID", -1);
        String username = prefs.getString("USERNAME", "Student");

        tvWelcomeStudent.setText("Welcome, " + username + "!");

        btnOrderFood.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, StudentMenuActivity.class));
        });

        Button btnReservations = findViewById(R.id.btnReservations);
        btnReservations.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, StudentReservationActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            startActivity(new Intent(StudentDashboardActivity.this, MainActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateWalletBalanceDisplay();
    }

    private void updateWalletBalanceDisplay() {
        if (currentUserId != -1) {
            User user = dbHelper.getUser(currentUserId);
            if (user != null) {
                tvWalletBalance.setText(String.format("E-Wallet Balance: $%.2f", user.getWalletBalance()));
            }
        }
    }
}

