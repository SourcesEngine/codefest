package com.example.practice.models;

public class Feedback {
    private int id;
    private int studentId;
    private int foodId;
    private float rating;
    private String comment;
    private String moderationStatus;
    
    // For display purposes
    private String studentName;
    private String foodName;

    public Feedback() {}

    public Feedback(int id, int studentId, int foodId, float rating, String comment, String moderationStatus) {
        this.id = id;
        this.studentId = studentId;
        this.foodId = foodId;
        this.rating = rating;
        this.comment = comment;
        this.moderationStatus = moderationStatus;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getFoodId() { return foodId; }
    public void setFoodId(int foodId) { this.foodId = foodId; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getModerationStatus() { return moderationStatus; }
    public void setModerationStatus(String moderationStatus) { this.moderationStatus = moderationStatus; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
}
