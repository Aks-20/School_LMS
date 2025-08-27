package com.ncu.School_Lms.course.irepository;

import java.util.List;

import com.ncu.School_Lms.course.models.CourseModel;

public interface ICourseRepository {
    List<CourseModel> GetAllCourses();
    CourseModel GetCourseById(String courseId);
    CourseModel GetCourseByName(String courseName);
    CourseModel AddCourse(CourseModel course);
    CourseModel DeleteCourseById(String courseId);
    CourseModel UpdateCourse(CourseModel course);

    Integer GetCourseCount();
    String GetCourseNameById(String courseId);
    String GetCourseIdByName(String courseName);
    Integer GetCourseCreditById(String courseId);
    Integer GetCourseCreditByName(String courseName);
}


