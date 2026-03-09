package com.example.practice;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Reservation;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class StudentReservationActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudentReservationAdapter adapter;
    private DatabaseHelper dbHelper;
    private int currentUserId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_reservation);

        dbHelper = new DatabaseHelper(this);

        SharedPreferences prefs = getSharedPreferences("CanteenAppPrefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getInt("USER_ID", -1);

        recyclerView = findViewById(R.id.recyclerViewReservations);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fabAddReservation = findViewById(R.id.fabAddReservation);
        fabAddReservation.setOnClickListener(v -> showAddReservationDialog());

        loadReservations();
    }

    private void loadReservations() {
        List<Reservation> reservations = dbHelper.getReservationsByStudent(currentUserId);
        adapter = new StudentReservationAdapter(this, reservations);
        recyclerView.setAdapter(adapter);
    }

    private void showAddReservationDialog() {
        String[] timeSlots = {
                "09:00 AM - 09:30 AM",
                "10:00 AM - 10:30 AM",
                "11:00 AM - 11:30 AM",
                "12:00 PM - 12:30 PM",
                "01:00 PM - 01:30 PM",
                "02:00 PM - 02:30 PM"
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select a Time Slot");
        builder.setItems(timeSlots, (dialog, which) -> {
            String selectedSlot = timeSlots[which];
            createReservation(selectedSlot);
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void createReservation(String timeSlot) {
        // Expiry time is typically 30 mins, we can just set an expiry string for now based on current time
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        String expiry = df.format(Calendar.getInstance().getTime()) + " (estimated)"; 

        Reservation res = new Reservation();
        res.setStudentId(currentUserId);
        res.setTimeSlot(timeSlot);
        res.setStatus("Pending");
        res.setExpiryTime("Wait for Staff Approval"); // We can handle proper expiry after approval if needed

        long id = dbHelper.addReservation(res);
        if (id > 0) {
            Toast.makeText(this, "Reservation pending approval.", Toast.LENGTH_SHORT).show();
            loadReservations();
        } else {
            Toast.makeText(this, "Failed to create reservation.", Toast.LENGTH_SHORT).show();
        }
    }
}
