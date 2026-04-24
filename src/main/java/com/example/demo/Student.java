package com.example.demo;

public class Student {
    private String name;
    private String major;
    private double gpa;

    // Constructor
    public Student(String name, String major, double gpa) {
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    // Custom Method: Memberikan predikat berdasarkan IPK
    public String getHonorStatus() {
        return (gpa >= 3.5) ? "Summacumlaude" : "Regular";
    }
}