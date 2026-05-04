package com.sst.studentcourse.service;

import com.sst.studentcourse.entity.Course;
import com.sst.studentcourse.exception.CourseNotFoundException;
import com.sst.studentcourse.exception.DuplicateCourseCodeException;
import com.sst.studentcourse.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // ── CREATE ────────────────────────────────────────────────
    public Course addCourse(Course course) {
        // Guard against duplicate course codes (integrity violation)
        courseRepository.findByCourseCode(course.getCourseCode()).ifPresent(existing -> {
            throw new DuplicateCourseCodeException(
                "Course with code '" + course.getCourseCode() + "' already exists.");
        });
        return courseRepository.save(course);
    }

    // ── READ ──────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id: " + id));
    }

    // ── UPDATE ────────────────────────────────────────────────
    public Course updateCourse(Long id, Course updatedData) {
        Course existing = getCourseById(id);

        // Check code uniqueness if it's being changed
        if (!existing.getCourseCode().equals(updatedData.getCourseCode())) {
            courseRepository.findByCourseCode(updatedData.getCourseCode()).ifPresent(other -> {
                throw new DuplicateCourseCodeException(
                    "Course code '" + updatedData.getCourseCode() + "' is already in use.");
            });
        }

        existing.setName(updatedData.getName());
        existing.setCourseCode(updatedData.getCourseCode());
        existing.setCredits(updatedData.getCredits());
        existing.setInstructor(updatedData.getInstructor());

        return courseRepository.save(existing);
    }
}
