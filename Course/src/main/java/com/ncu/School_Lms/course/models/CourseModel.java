package com.ncu.School_Lms.course.models;

public class CourseModel {
    private String courseId;
    private String courseName;
    private int credit;
    private int studentCount;

    public CourseModel() {}

    public CourseModel(String courseId, String courseName, int credit, int studentCount) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
        this.studentCount = studentCount;
    }

    public String getCourseId() {
        return courseId;
    }
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }
    public void setCredit(int credit) {
        this.credit = credit;
    }

    public int getStudentCount() {
        return studentCount;
    }
    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }
}
