package com.lms;

import com.lms.entities.*;
import com.lms.repositories.CourseRepository;
import com.lms.repositories.InstructorRepository;
import com.lms.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initDatabase(
            StudentRepository studentRepository,
            InstructorRepository instructorRepository,
            CourseRepository courseRepository) {
        return args -> {
            if (courseRepository.count() > 0)
                return;

            // Sample Instructors
            Instructor inst1 = new Instructor();
            inst1.setUserId("1001");
            inst1.setName("Dr. Chala Birbirso");
            inst1.setEmail("chala@university.edu");
            inst1.setPassword(passwordEncoder.encode("password"));
            inst1.setRole(Role.ROLE_INSTRUCTOR);
            inst1 = instructorRepository.save(inst1);

            Instructor inst2 = new Instructor();
            inst2.setUserId("2001");
            inst2.setName("Dr. Dan Tola");
            inst2.setEmail("dan@university.edu");
            inst2.setPassword(passwordEncoder.encode("password"));
            inst2.setRole(Role.ROLE_INSTRUCTOR);
            inst2 = instructorRepository.save(inst2);

            // Sample Students
            Student s1 = new Student();
            s1.setUserId("S001");
            s1.setName("Maty Teferi");
            s1.setEmail("maty@student.edu");
            s1.setPassword(passwordEncoder.encode("password"));
            s1.setRole(Role.ROLE_STUDENT);
            s1 = studentRepository.save(s1);

            Student s2 = new Student();
            s2.setUserId("S002");
            s2.setName("Mikias Abera");
            s2.setEmail("mikias@student.edu");
            s2.setPassword(passwordEncoder.encode("password"));
            s2.setRole(Role.ROLE_STUDENT);
            s2 = studentRepository.save(s2);

            // Sample Course
            Course course1 = new Course();
            course1.setCourseId("CSEg2202");
            course1.setCourseName("Intro to Java OOP");
            course1.setInstructor(inst1);

            Lecture lec1 = new Lecture(null, "Java Basics", "Intro content", LocalDateTime.now().plusDays(1));
            Quiz q1 = new Quiz(null, "Java Quiz 1", 20, LocalDateTime.now().plusDays(2),
                    LocalDateTime.now().plusDays(3));
            Assignment a1 = new Assignment(null, "Java Assignment 1", LocalDateTime.now().plusDays(5));

            course1.getLectures().add(lec1);
            course1.getQuizzes().add(q1);
            course1.getAssignments().add(a1);

            course1 = courseRepository.save(course1);

            Course course2 = new Course();
            course2.setCourseId("WEB300");
            course2.setCourseName("Advanced Web Development");
            course2.setInstructor(inst2);
            courseRepository.save(course2);

            Course course3 = new Course();
            course3.setCourseId("DS101");
            course3.setCourseName("Data Science with Python");
            course3.setInstructor(inst1);
            courseRepository.save(course3);

            Course course4 = new Course();
            course4.setCourseId("RCT202");
            course4.setCourseName("React Mastery");
            course4.setInstructor(inst2);
            courseRepository.save(course4);

            // Register student
            s1.getRegisteredCourses().add(course1);
            studentRepository.save(s1);

            System.out.println("Sample data initialized!");
        };
    }
}
