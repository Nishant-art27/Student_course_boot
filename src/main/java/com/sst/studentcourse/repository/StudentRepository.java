package com.sst.studentcourse.repository;

import com.sst.studentcourse.entity.Student;
import com.sst.studentcourse.dto.StudentCourseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find by email (used for duplicate check)
    Optional<Student> findByEmail(String email);

    // Find students by branch
    List<Student> findByBranch(String branch);

    // Find students by year of study
    List<Student> findByYearOfStudy(Integer year);

    // ── Custom INNER JOIN Query ───────────────────────────────
    // Returns list of [studentName, studentEmail, courseName, courseCode]
    // using JPQL JOIN - fulfills the assignment's inner join requirement
    @Query("SELECT new com.sst.studentcourse.dto.StudentCourseDTO(" +
           "s.id, s.name, s.email, s.branch, c.id, c.name, c.courseCode, c.instructor) " +
           "FROM Student s JOIN s.courses c " +
           "ORDER BY s.name, c.name")
    List<StudentCourseDTO> findAllStudentCourseEnrollments();
}
