package com.sst.studentcourse.repository;

import com.sst.studentcourse.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Find by course code (used for duplicate check)
    Optional<Course> findByCourseCode(String courseCode);

    // Find by instructor
    List<Course> findByInstructor(String instructor);

    // Find courses with minimum credits
    List<Course> findByCreditsGreaterThanEqual(Integer minCredits);

    // Count students per course using JPQL
    @Query("SELECT c.name, COUNT(s) FROM Course c JOIN c.students s GROUP BY c.name ORDER BY COUNT(s) DESC")
    List<Object[]> findCourseEnrollmentCounts();
}
