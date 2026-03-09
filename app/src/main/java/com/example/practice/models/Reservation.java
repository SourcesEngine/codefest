package com.example.practice.models;

public class Reservation {
    private int id;
    private int studentId;
    private String timeSlot;
    private String status;
    private String expiryTime;
    private String studentName; // Added for display

    public Reservation() {}

    public Reservation(int id, int studentId, String timeSlot, String status, String expiryTime) {
        this.id = id;
        this.studentId = studentId;
        this.timeSlot = timeSlot;
        this.status = status;
        this.expiryTime = expiryTime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getExpiryTime() { return expiryTime; }
    public void setExpiryTime(String expiryTime) { this.expiryTime = expiryTime; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
}
