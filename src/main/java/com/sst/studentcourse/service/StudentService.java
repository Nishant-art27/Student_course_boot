package com.sst.studentcourse.service;

import com.sst.studentcourse.dto.StudentCourseDTO;
import com.sst.studentcourse.entity.Student;
import com.sst.studentcourse.exception.DuplicateEmailException;
import com.sst.studentcourse.exception.StudentNotFoundException;
import com.sst.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ── CREATE ────────────────────────────────────────────────
    public Student addStudent(Student student) {
        // Check for duplicate email (integrity violation guard)
        studentRepository.findByEmail(student.getEmail()).ifPresent(existing -> {
            throw new DuplicateEmailException(
                "A student with email '" + student.getEmail() + "' already exists.");
        });
        return studentRepository.save(student);
    }

    // ── READ ──────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<StudentCourseDTO> getStudentCourseEnrollments() {
        return studentRepository.findAllStudentCourseEnrollments();
    }

    // ── UPDATE ────────────────────────────────────────────────
    public Student updateStudent(Long id, Student updatedData) {
        Student existing = getStudentById(id);

        // If email is being changed, check it's not taken by another student
        if (!existing.getEmail().equals(updatedData.getEmail())) {
            studentRepository.findByEmail(updatedData.getEmail()).ifPresent(other -> {
                throw new DuplicateEmailException(
                    "Email '" + updatedData.getEmail() + "' is already used by another student.");
            });
        }

        existing.setName(updatedData.getName());
        existing.setEmail(updatedData.getEmail());
        existing.setBranch(updatedData.getBranch());
        existing.setYearOfStudy(updatedData.getYearOfStudy());

        return studentRepository.save(existing);
    }
}
