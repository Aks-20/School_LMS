package com.ncu.School_LMS.Enrollment.irepository;

import java.util.List;
import com.ncu.School_LMS.Enrollment.models.Enrollment;

public interface EnrollmentRepository {
    List<Enrollment> getAllEnrollments();
    List<Enrollment> getEnrollmentByRollNumber(String rollNumber);
    List<Enrollment> getEnrollmentByCourseId(String courseId);
    void addEnrollment(Enrollment enrollment);
    void deleteEnrollmentByRollNumber(String rollNumber);
}
