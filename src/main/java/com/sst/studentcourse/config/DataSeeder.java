package com.sst.studentcourse.config;

import com.sst.studentcourse.entity.Course;
import com.sst.studentcourse.entity.Student;
import com.sst.studentcourse.repository.CourseRepository;
import com.sst.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public DataSeeder(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        // ── Seed 10 Courses ───────────────────────────────────
        List<Course> courses = List.of(
            new Course("Data Structures & Algorithms", "CS101", 4, "Dr. Arjun Mehta"),
            new Course("Database Management Systems", "CS102", 4, "Prof. Sneha Iyer"),
            new Course("Operating Systems",            "CS103", 4, "Dr. Rohit Sharma"),
            new Course("Computer Networks",            "CS104", 3, "Prof. Meera Nair"),
            new Course("Machine Learning",             "CS201", 4, "Dr. Priya Venkat"),
            new Course("Web Development",              "CS202", 3, "Prof. Karan Desai"),
            new Course("Software Engineering",         "CS203", 3, "Dr. Anil Kumar"),
            new Course("Cloud Computing",              "CS301", 3, "Prof. Divya Rao"),
            new Course("Cybersecurity Fundamentals",   "CS302", 3, "Dr. Suresh Pillai"),
            new Course("Discrete Mathematics",         "MA101", 4, "Prof. Lakshmi Bhat")
        );
        courseRepository.saveAll(courses);

        // ── Seed 10 Students (with enrollments) ──────────────
        Student s1 = new Student("Aarav Sharma",    "aarav.sharma@sst.edu",    "CSE", 1);
        Student s2 = new Student("Diya Patel",      "diya.patel@sst.edu",      "CSE", 1);
        Student s3 = new Student("Rohan Gupta",     "rohan.gupta@sst.edu",     "CSE", 2);
        Student s4 = new Student("Ananya Singh",    "ananya.singh@sst.edu",    "ECE", 2);
        Student s5 = new Student("Vikram Nair",     "vikram.nair@sst.edu",     "CSE", 3);
        Student s6 = new Student("Priya Reddy",     "priya.reddy@sst.edu",     "ECE", 3);
        Student s7 = new Student("Arjun Joshi",     "arjun.joshi@sst.edu",     "CSE", 2);
        Student s8 = new Student("Kavya Menon",     "kavya.menon@sst.edu",     "CSE", 1);
        Student s9 = new Student("Siddharth Rao",   "siddharth.rao@sst.edu",   "ME",  4);
        Student s10 = new Student("Ishaan Verma",   "ishaan.verma@sst.edu",    "CSE", 3);

        // Enroll students in courses
        s1.getCourses().addAll(List.of(courses.get(0), courses.get(1), courses.get(9)));
        s2.getCourses().addAll(List.of(courses.get(0), courses.get(5), courses.get(9)));
        s3.getCourses().addAll(List.of(courses.get(1), courses.get(2), courses.get(4)));
        s4.getCourses().addAll(List.of(courses.get(3), courses.get(6), courses.get(8)));
        s5.getCourses().addAll(List.of(courses.get(4), courses.get(7), courses.get(8)));
        s6.getCourses().addAll(List.of(courses.get(2), courses.get(3), courses.get(5)));
        s7.getCourses().addAll(List.of(courses.get(0), courses.get(4), courses.get(6)));
        s8.getCourses().addAll(List.of(courses.get(1), courses.get(5), courses.get(9)));
        s9.getCourses().addAll(List.of(courses.get(6), courses.get(7)));
        s10.getCourses().addAll(List.of(courses.get(4), courses.get(7), courses.get(8)));

        studentRepository.saveAll(
            List.of(s1, s2, s3, s4, s5, s6, s7, s8, s9, s10)
        );

        System.out.println("✅ Database seeded: 10 students, 10 courses, enrollments created.");
    }
}
