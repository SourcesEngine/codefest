package com.example.practice.models;

public class Order {
    private int id;
    private int studentId;
    private double totalCost;
    private String paymentMethod;
    private String status;
    private String timestamp;
    private String studentName; // Added for display purposes

    public Order() {}

    public Order(int id, int studentId, double totalCost, String paymentMethod, String status, String timestamp) {
        this.id = id;
        this.studentId = studentId;
        this.totalCost = totalCost;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
}
