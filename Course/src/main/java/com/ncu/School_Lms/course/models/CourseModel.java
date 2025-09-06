package com.ncu.School_Lms.course.models;

public class CourseModel {

    String _CourseName;
    int _Credit;
    String _CourseId;
    
        public CourseModel() 
    {
        // Default constructor
    }

    public CourseModel(String courseId, String courseName, Integer credit) 
    {
        this._CourseId = courseId;
        this._CourseName = courseName;
        this._Credit = credit;
    }

    // setters and getters
    public String getCourseId() 
    {
        return _CourseId;
    }

    public void setCourseId(String courseId) 
    {
        _CourseId = courseId;
    }

    public String getCourseName() 
    {
        return _CourseName;
    }

    public void setCourseName(String courseName) 
    {
        _CourseName = courseName;
    }

    public Integer getCredit() 
    {
        return _Credit;
    }

    public void setCredit(Integer credits) 
    {
        _Credit = credits;
    }

}