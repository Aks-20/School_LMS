package com.ncu.School_LMS.Enrollment.models;

public class Enrollment {
    private String studentRollNumber;
    private String courseId;


    public Enrollment() {
    }
    public Enrollment(String rollNumber, String courseId) {
        this.studentRollNumber = rollNumber;
        this.courseId = courseId;
    }
     

    // Getters
    public String getStudentRollNumber() {
        return studentRollNumber;
    }

    public String getCourseId() {
        return courseId;
    }

    // Setters
    public void setStudentRollNumber(String studentRollNumber) {
        this.studentRollNumber = studentRollNumber;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
}
