package com.ncu.School_Lms.course.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ncu.School_Lms.course.irepository.ICourseRepository;
import com.ncu.School_Lms.course.models.CourseModel;

@Repository("CourseRepositoryImpl")
public class CourseRepositoryImpl implements ICourseRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public CourseRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<CourseModel> GetAllCourses() {
        try {
            String sql = "SELECT * FROM course"; // ✅ fixed
            return jdbcTemplate.query(sql, new CourseRowMapper());
        } catch (Exception e) {
            System.out.println("Error fetching courses: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public CourseModel GetCourseById(String courseId) {
        try {
            String sql = "SELECT * FROM course WHERE course_id=?";
            return jdbcTemplate.queryForObject(sql, new CourseRowMapper(), courseId);
        } catch (Exception e) {
            System.out.println("Error fetching course by id: " + e.getMessage());
            return null;
        }
    }

    @Override
    public CourseModel GetCourseByName(String courseName) {
        try {
            String sql = "SELECT * FROM course WHERE LOWER(course_name)=?";
            return jdbcTemplate.queryForObject(sql, new CourseRowMapper(), courseName.toLowerCase());
        } catch (Exception e) {
            System.out.println("Error fetching course by name: " + e.getMessage());
            return null;
        }
    }

    @Override
    public CourseModel AddCourse(CourseModel course) {
        try {
            String sql = "INSERT INTO course(course_id, course_name, credit, student_count) VALUES(?,?,?,?)";
            jdbcTemplate.update(sql, course.getCourseId(), course.getCourseName(), course.getCredit(), course.getStudentCount());
            return course;
        } catch (Exception e) {
            System.out.println("Error adding course: " + e.getMessage());
            return null;
        }
    }

    @Override
    public CourseModel DeleteCourseById(String courseId) {
        CourseModel course = GetCourseById(courseId);
        if (course == null) return null;

        try {
            String sql = "DELETE FROM course WHERE course_id=?";
            jdbcTemplate.update(sql, courseId);
            return course;
        } catch (Exception e) {
            System.out.println("Error deleting course: " + e.getMessage());
            return null;
        }
    }

    @Override
    public CourseModel UpdateCourse(CourseModel course) {
        try {
            String sql = "UPDATE course SET course_name=?, credit=?, student_count=? WHERE course_id=?";
            jdbcTemplate.update(sql, course.getCourseName(), course.getCredit(), course.getStudentCount(), course.getCourseId());
            return course;
        } catch (Exception e) {
            System.out.println("Error updating course: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Integer GetCourseCount() {
        try {
            String sql = "SELECT COUNT(*) FROM course";
            return jdbcTemplate.queryForObject(sql, Integer.class);
        } catch (Exception e) {
            System.out.println("Error fetching course count: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public String GetCourseNameById(String courseId) {
        try {
            String sql = "SELECT course_name FROM course WHERE course_id=?";
            return jdbcTemplate.queryForObject(sql, String.class, courseId);
        } catch (Exception e) {
            System.out.println("Error fetching course name by id: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String GetCourseIdByName(String courseName) {
        try {
            String sql = "SELECT course_id FROM course WHERE course_name=?";
            return jdbcTemplate.queryForObject(sql, String.class, courseName);
        } catch (Exception e) {
            System.out.println("Error fetching course id by name: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Integer GetCourseCreditById(String courseId) {
        try {
            String sql = "SELECT credit FROM course WHERE course_id=?";
            return jdbcTemplate.queryForObject(sql, Integer.class, courseId);
        } catch (Exception e) {
            System.out.println("Error fetching credit by id: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public Integer GetCourseCreditByName(String courseName) {
        try {
            String sql = "SELECT credit FROM course WHERE course_name=?";
            return jdbcTemplate.queryForObject(sql, Integer.class, courseName);
        } catch (Exception e) {
            System.out.println("Error fetching credit by name: " + e.getMessage());
            return 0;
        }
    }
}
