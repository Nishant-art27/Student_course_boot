package com.sst.studentcourse.service;

import com.sst.studentcourse.entity.Student;
import com.sst.studentcourse.exception.DuplicateEmailException;
import com.sst.studentcourse.exception.StudentNotFoundException;
import com.sst.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student sampleStudent;

    @BeforeEach
    void setUp() {
        sampleStudent = new Student("Aarav Sharma", "aarav@sst.edu", "CSE", 1);
        sampleStudent.setId(1L);
    }

    // ── addStudent ────────────────────────────────────────────

    @Test
    @DisplayName("addStudent: saves and returns student when email is unique")
    void addStudent_ShouldSave_WhenEmailIsNew() {
        when(studentRepository.findByEmail("aarav@sst.edu")).thenReturn(Optional.empty());
        when(studentRepository.save(any(Student.class))).thenReturn(sampleStudent);

        Student result = studentService.addStudent(sampleStudent);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Aarav Sharma");
        verify(studentRepository, times(1)).save(sampleStudent);
    }

    @Test
    @DisplayName("addStudent: throws DuplicateEmailException when email already exists")
    void addStudent_ShouldThrow_WhenEmailExists() {
        when(studentRepository.findByEmail("aarav@sst.edu"))
                .thenReturn(Optional.of(sampleStudent));

        assertThatThrownBy(() -> studentService.addStudent(sampleStudent))
                .isInstanceOf(DuplicateEmailException.class)
                .hasMessageContaining("aarav@sst.edu");

        verify(studentRepository, never()).save(any());
    }

    // ── getAllStudents ─────────────────────────────────────────

    @Test
    @DisplayName("getAllStudents: returns list of all students")
    void getAllStudents_ShouldReturnList() {
        Student s2 = new Student("Diya Patel", "diya@sst.edu", "ECE", 2);
        s2.setId(2L);
        when(studentRepository.findAll()).thenReturn(List.of(sampleStudent, s2));

        List<Student> result = studentService.getAllStudents();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo("Aarav Sharma");
        assertThat(result.get(1).getName()).isEqualTo("Diya Patel");
    }

    @Test
    @DisplayName("getAllStudents: returns empty list when no students")
    void getAllStudents_ShouldReturnEmptyList_WhenNoneExist() {
        when(studentRepository.findAll()).thenReturn(List.of());

        List<Student> result = studentService.getAllStudents();

        assertThat(result).isEmpty();
    }

    // ── getStudentById ────────────────────────────────────────

    @Test
    @DisplayName("getStudentById: returns student when found")
    void getStudentById_ShouldReturn_WhenExists() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(sampleStudent));

        Student result = studentService.getStudentById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getEmail()).isEqualTo("aarav@sst.edu");
    }

    @Test
    @DisplayName("getStudentById: throws StudentNotFoundException when not found")
    void getStudentById_ShouldThrow_WhenNotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.getStudentById(99L))
                .isInstanceOf(StudentNotFoundException.class)
                .hasMessageContaining("99");
    }

    // ── updateStudent ─────────────────────────────────────────

    @Test
    @DisplayName("updateStudent: updates student fields correctly")
    void updateStudent_ShouldUpdateFields() {
        Student updated = new Student("Aarav S.", "aarav@sst.edu", "ECE", 2);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(sampleStudent));
        when(studentRepository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));

        Student result = studentService.updateStudent(1L, updated);

        assertThat(result.getName()).isEqualTo("Aarav S.");
        assertThat(result.getBranch()).isEqualTo("ECE");
        assertThat(result.getYearOfStudy()).isEqualTo(2);
    }

    @Test
    @DisplayName("updateStudent: throws DuplicateEmailException when new email is taken")
    void updateStudent_ShouldThrow_WhenNewEmailTaken() {
        Student anotherStudent = new Student("Diya", "taken@sst.edu", "ECE", 2);
        anotherStudent.setId(2L);

        Student updateRequest = new Student("Aarav S.", "taken@sst.edu", "CSE", 1);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(sampleStudent));
        when(studentRepository.findByEmail("taken@sst.edu"))
                .thenReturn(Optional.of(anotherStudent));

        assertThatThrownBy(() -> studentService.updateStudent(1L, updateRequest))
                .isInstanceOf(DuplicateEmailException.class);

        verify(studentRepository, never()).save(any());
    }
}
