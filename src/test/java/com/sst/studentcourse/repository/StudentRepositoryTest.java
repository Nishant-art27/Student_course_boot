package com.sst.studentcourse.repository;

import com.sst.studentcourse.dto.StudentCourseDTO;
import com.sst.studentcourse.entity.Course;
import com.sst.studentcourse.entity.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest  // Spins up in-memory H2, loads JPA context only
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    @DisplayName("findByEmail: returns student when email matches")
    void findByEmail_ShouldReturn_WhenExists() {
        Student s = new Student("Test User", "test@sst.edu", "CSE", 1);
        studentRepository.save(s);

        Optional<Student> result = studentRepository.findByEmail("test@sst.edu");

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Test User");
    }

    @Test
    @DisplayName("findByEmail: returns empty when email not found")
    void findByEmail_ShouldReturnEmpty_WhenNotFound() {
        Optional<Student> result = studentRepository.findByEmail("nobody@nowhere.com");
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("findByBranch: returns only students in given branch")
    void findByBranch_ShouldReturnMatchingStudents() {
        studentRepository.save(new Student("A", "a@sst.edu", "CSE", 1));
        studentRepository.save(new Student("B", "b@sst.edu", "ECE", 2));
        studentRepository.save(new Student("C", "c@sst.edu", "CSE", 3));

        List<Student> cseStudents = studentRepository.findByBranch("CSE");

        assertThat(cseStudents).hasSize(2);
        cseStudents.forEach(st -> assertThat(st.getBranch()).isEqualTo("CSE"));
    }

    @Test
    @DisplayName("findAllStudentCourseEnrollments: returns JOIN results for enrolled students")
    void findAllStudentCourseEnrollments_ShouldReturnEnrolledPairs() {
        Course course = new Course("DSA", "CS101", 4, "Dr. Test");
        courseRepository.save(course);

        Student student = new Student("Join Tester", "join@sst.edu", "CSE", 1);
        student.getCourses().add(course);
        studentRepository.save(student);

        List<StudentCourseDTO> results = studentRepository.findAllStudentCourseEnrollments();

        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getStudentName()).isEqualTo("Join Tester");
        assertThat(results.get(0).getCourseCode()).isEqualTo("CS101");
    }

    @Test
    @DisplayName("findAllStudentCourseEnrollments: excludes students with no courses")
    void findAllEnrollments_ShouldExclude_UnenrolledStudents() {
        // Student with no courses - should NOT appear in INNER JOIN result
        studentRepository.save(new Student("No Course", "nocourse@sst.edu", "ME", 2));

        List<StudentCourseDTO> results = studentRepository.findAllStudentCourseEnrollments();

        boolean found = results.stream()
                .anyMatch(e -> e.getStudentEmail().equals("nocourse@sst.edu"));
        assertThat(found).isFalse();
    }
}
