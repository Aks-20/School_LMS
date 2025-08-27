package com.ncu.School_Lms.course.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ncu.School_Lms.course.models.CourseModel;

public class CourseRowMapper implements RowMapper<CourseModel> {

    @Override
    public CourseModel mapRow(ResultSet rs, int rowNum) throws SQLException {
        String courseId = rs.getString("course_id");
        String courseName = rs.getString("course_name");
        int credits = rs.getInt("credit");
        int studentCount = rs.getInt("student_count");

        return new CourseModel(courseId, courseName, credits, studentCount);
    }
}
