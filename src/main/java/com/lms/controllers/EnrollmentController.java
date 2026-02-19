package com.lms.controllers;

import com.lms.entities.Course;
import com.lms.entities.Student;
import com.lms.repositories.CourseRepository;
import com.lms.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/enrollment")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @PostMapping("/{courseId}")
    public ResponseEntity<?> enrollInCourse(@PathVariable Long courseId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (student.getRegisteredCourses().contains(course)) {
            return ResponseEntity.badRequest().body("Already enrolled");
        }

        student.getRegisteredCourses().add(course);
        studentRepository.save(student);

        return ResponseEntity.ok(Map.of("message", "Enrolled successfully"));
    }

    @GetMapping("/{courseId}/status")
    public ResponseEntity<?> checkEnrollmentStatus(@PathVariable Long courseId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        boolean isEnrolled = student.getRegisteredCourses().contains(course);

        return ResponseEntity.ok(Map.of("enrolled", isEnrolled));
    }
}
