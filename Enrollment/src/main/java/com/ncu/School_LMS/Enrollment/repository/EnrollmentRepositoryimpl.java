package com.ncu.School_LMS.Enrollment.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ncu.School_LMS.Enrollment.irepository.EnrollmentRepository;
import com.ncu.School_LMS.Enrollment.models.Enrollment;

@Repository
public class EnrollmentRepositoryimpl implements EnrollmentRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public EnrollmentRepositoryimpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        try {
            String sql = "SELECT s_id, c_id FROM enrollment";
            return jdbcTemplate.query(sql, new EnrollmentRowMapper());
        } catch (Exception e) {
            throw new RuntimeException("Error fetching enrollments", e);
        }
    }

    @Override
    public List<Enrollment> getEnrollmentByRollNumber(String rollNumber) {
        try {
            String sql = "SELECT s_id, c_id FROM enrollment WHERE s_id = ?";
            return jdbcTemplate.query(sql, new EnrollmentRowMapper(), rollNumber);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching enrollments by roll number", e);
        }
    }

    @Override
    public List<Enrollment> getEnrollmentByCourseId(String courseId) {
        try {
            String sql = "SELECT s_id, c_id FROM enrollment WHERE c_id = ?";
            return jdbcTemplate.query(sql, new EnrollmentRowMapper(), courseId);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching enrollments by course ID", e);
        }
    }
@Override
public void addEnrollment(Enrollment enrollment) {
    try {
        System.out.println("DEBUG: StudentRollNumber = " + enrollment.getStudentRollNumber());
        System.out.println("DEBUG: CourseId = " + enrollment.getCourseId());

        String sql = "INSERT INTO enrollment (s_id, c_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, enrollment.getStudentRollNumber(), enrollment.getCourseId());
    } catch (Exception e) {
        throw new RuntimeException("Error adding enrollment", e);
    }
}



    @Override
    public void deleteEnrollmentByRollNumber(String rollNumber) {
        try {
            String sql = "DELETE FROM enrollment WHERE s_id = ?";
            jdbcTemplate.update(sql, rollNumber);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting enrollment", e);
        }
    }
}
