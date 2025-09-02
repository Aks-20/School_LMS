package com.ncu.school.teacher.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.ncu.school.teacher.model.Teacher;


public class TeacherRowMapper implements RowMapper<Teacher>{

    @Override
    public Teacher mapRow(ResultSet rs,int rownum) throws SQLException{
        if(rs == null){
            return null;
        }

        String teacherId = rs.getString("t_id");
        String teacherName = rs.getString("t_name");
        return new Teacher(teacherId,teacherName);
    }
}
