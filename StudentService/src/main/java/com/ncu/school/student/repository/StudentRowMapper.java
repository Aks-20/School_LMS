package com.ncu.school.student.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.ncu.school.student.model.Student;

public class StudentRowMapper implements RowMapper<Student> {

    @Override
    public Student mapRow(ResultSet rs, int rownum) throws SQLException {
        if (rs == null) {
            return null;
        }

        String studentId = rs.getString("s_id");
        String studentName = rs.getString("s_name");
        return new Student(studentId, studentName);
    }
}
