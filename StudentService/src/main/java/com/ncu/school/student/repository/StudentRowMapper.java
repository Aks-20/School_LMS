package com.ncu.school.student.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.ncu.school.student.model.Student;
import org.springframework.lang.Nullable;
public class StudentRowMapper implements RowMapper<Student> {

    @Override
    @Nullable
    public Student mapRow(@Nullable ResultSet rs, int rownum) throws SQLException {
        if (rs == null) {
            return null;
        }

        Student student = new Student();
        student.set_StudentId(rs.getString("s_id"));
        student.set_StudentName(rs.getString("s_name"));
        return student;
    }
}
