package com.example.practice;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Feedback;

public class LeaveFeedbackActivity extends AppCompatActivity {

    private int foodId;
    private int currentUserId;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leave_feedback);

        dbHelper = new DatabaseHelper(this);
        
        SharedPreferences prefs = getSharedPreferences("CanteenAppPrefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getInt("USER_ID", -1);

        foodId = getIntent().getIntExtra("FOOD_ID", -1);
        String foodName = getIntent().getStringExtra("FOOD_NAME");

        TextView tvFoodName = findViewById(R.id.tvFoodName);
        if (foodName != null) {
            tvFoodName.setText(foodName);
        }

        RatingBar ratingBar = findViewById(R.id.ratingBar);
        EditText etComment = findViewById(R.id.etComment);
        Button btnSubmitFeedback = findViewById(R.id.btnSubmitFeedback);

        btnSubmitFeedback.setOnClickListener(v -> {
            float rating = ratingBar.getRating();
            String comment = etComment.getText().toString().trim();

            Feedback feedback = new Feedback();
            feedback.setStudentId(currentUserId);
            feedback.setFoodId(foodId);
            feedback.setRating(rating);
            feedback.setComment(comment);
            feedback.setModerationStatus("Pending"); // Requires admin moderation

            long id = dbHelper.addFeedback(feedback);
            if (id > 0) {
                Toast.makeText(this, "Feedback submitted for review!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to submit feedback", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
