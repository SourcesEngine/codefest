package com.example.practice;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.practice.database.DatabaseHelper;

public class AdminDashboardActivity extends AppCompatActivity {

    private EditText etStaffUsername, etStaffPassword;
    private Button btnRegisterStaff, btnLogout, btnManageMenu, btnModerateFeedback;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        dbHelper = new DatabaseHelper(this);

        etStaffUsername = findViewById(R.id.etStaffUsername);
        etStaffPassword = findViewById(R.id.etStaffPassword);
        btnRegisterStaff = findViewById(R.id.btnRegisterStaff);
        btnLogout = findViewById(R.id.btnLogout);
        btnManageMenu = findViewById(R.id.btnManageMenu);
        btnModerateFeedback = findViewById(R.id.btnModerateFeedback);

        btnRegisterStaff.setOnClickListener(v -> registerStaff());

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, MainActivity.class));
            finish();
        });

        btnManageMenu.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, ManageMenuActivity.class));
        });

        btnModerateFeedback.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, AdminFeedbackActivity.class));
        });
    }

    private void registerStaff() {
        String username = etStaffUsername.getText().toString().trim();
        String password = etStaffPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.KEY_USERNAME, username);
        values.put(DatabaseHelper.KEY_PASSWORD, password);
        values.put(DatabaseHelper.KEY_ROLE, "Staff");
        values.put(DatabaseHelper.KEY_WALLET_BALANCE, 0.0);

        long result = db.insert(DatabaseHelper.TABLE_USERS, null, values);

        if (result == -1) {
            Toast.makeText(this, "Failed to register staff. Username might exist.", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Staff Registered Successfully", Toast.LENGTH_SHORT).show();
            etStaffUsername.setText("");
            etStaffPassword.setText("");
        }
    }
}
