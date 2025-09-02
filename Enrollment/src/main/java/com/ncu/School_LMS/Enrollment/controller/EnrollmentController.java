package com.ncu.School_LMS.Enrollment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ncu.School_LMS.Enrollment.dto.EnrollmentDto;
import com.ncu.School_LMS.Enrollment.services.EnrollmentService;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<EnrollmentDto>> getAllEnrollments() {
        try {
            List<EnrollmentDto> enrollments = enrollmentService.getAllEnrollments();
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @GetMapping("/rollnumber/{rollNumber}")
    public ResponseEntity<List<EnrollmentDto>> getEnrollmentByRollNumber(
            @PathVariable String rollNumber) {
        try {
            List<EnrollmentDto> enrollments = enrollmentService.getEnrollmentByRollNumber(rollNumber);
            if (enrollments.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @GetMapping("/courseid/{courseId}")
    public ResponseEntity<List<EnrollmentDto>> getEnrollmentByCourseId(
            @PathVariable String courseId) {
        try {
            List<EnrollmentDto> enrollments = enrollmentService.getEnrollmentByCourseId(courseId);
            if (enrollments.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @PostMapping("/add")
    public ResponseEntity<String> addEnrollment(@RequestBody EnrollmentDto enrollment) {
        try {
            enrollmentService.addEnrollment(enrollment);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Enrollment created successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error adding enrollment: " + e.getMessage());
        }
    }

    @DeleteMapping("/{rollNumber}")
    public ResponseEntity<String> deleteEnrollmentByRollNumber(@PathVariable String rollNumber) {
        try {
            enrollmentService.deleteEnrollmentByRollNumber(rollNumber);
            return ResponseEntity.ok("Enrollment deleted successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting enrollment: " + e.getMessage());
        }
    }
}
