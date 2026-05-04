package com.sst.studentcourse.service;

import com.sst.studentcourse.entity.Course;
import com.sst.studentcourse.exception.CourseNotFoundException;
import com.sst.studentcourse.exception.DuplicateCourseCodeException;
import com.sst.studentcourse.repository.CourseRepository;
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
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    private Course sampleCourse;

    @BeforeEach
    void setUp() {
        sampleCourse = new Course("Data Structures", "CS101", 4, "Dr. Mehta");
        sampleCourse.setId(1L);
    }

    // ── addCourse ─────────────────────────────────────────────

    @Test
    @DisplayName("addCourse: saves and returns course when code is unique")
    void addCourse_ShouldSave_WhenCodeIsNew() {
        when(courseRepository.findByCourseCode("CS101")).thenReturn(Optional.empty());
        when(courseRepository.save(any(Course.class))).thenReturn(sampleCourse);

        Course result = courseService.addCourse(sampleCourse);

        assertThat(result).isNotNull();
        assertThat(result.getCourseCode()).isEqualTo("CS101");
        verify(courseRepository, times(1)).save(sampleCourse);
    }

    @Test
    @DisplayName("addCourse: throws DuplicateCourseCodeException when code already exists")
    void addCourse_ShouldThrow_WhenCodeExists() {
        when(courseRepository.findByCourseCode("CS101"))
                .thenReturn(Optional.of(sampleCourse));

        assertThatThrownBy(() -> courseService.addCourse(sampleCourse))
                .isInstanceOf(DuplicateCourseCodeException.class)
                .hasMessageContaining("CS101");

        verify(courseRepository, never()).save(any());
    }

    // ── getAllCourses ─────────────────────────────────────────

    @Test
    @DisplayName("getAllCourses: returns all courses")
    void getAllCourses_ShouldReturnList() {
        Course c2 = new Course("DBMS", "CS102", 4, "Prof. Iyer");
        c2.setId(2L);
        when(courseRepository.findAll()).thenReturn(List.of(sampleCourse, c2));

        List<Course> result = courseService.getAllCourses();

        assertThat(result).hasSize(2);
        assertThat(result.get(1).getCourseCode()).isEqualTo("CS102");
    }

    // ── getCourseById ─────────────────────────────────────────

    @Test
    @DisplayName("getCourseById: returns course when found")
    void getCourseById_ShouldReturn_WhenExists() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(sampleCourse));

        Course result = courseService.getCourseById(1L);

        assertThat(result.getName()).isEqualTo("Data Structures");
    }

    @Test
    @DisplayName("getCourseById: throws CourseNotFoundException when not found")
    void getCourseById_ShouldThrow_WhenNotFound() {
        when(courseRepository.findById(55L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.getCourseById(55L))
                .isInstanceOf(CourseNotFoundException.class)
                .hasMessageContaining("55");
    }

    // ── updateCourse ──────────────────────────────────────────

    @Test
    @DisplayName("updateCourse: updates course fields when code is unchanged")
    void updateCourse_ShouldUpdate_WhenCodeSame() {
        Course updated = new Course("DSA Advanced", "CS101", 4, "Dr. New");
        when(courseRepository.findById(1L)).thenReturn(Optional.of(sampleCourse));
        when(courseRepository.save(any(Course.class))).thenAnswer(i -> i.getArgument(0));

        Course result = courseService.updateCourse(1L, updated);

        assertThat(result.getName()).isEqualTo("DSA Advanced");
        assertThat(result.getInstructor()).isEqualTo("Dr. New");
    }

    @Test
    @DisplayName("updateCourse: throws exception when new course code is already taken")
    void updateCourse_ShouldThrow_WhenNewCodeTaken() {
        Course other = new Course("DBMS", "CS102", 4, "Prof. Iyer");
        other.setId(2L);

        Course updateRequest = new Course("DSA+", "CS102", 4, "Dr. Mehta");

        when(courseRepository.findById(1L)).thenReturn(Optional.of(sampleCourse));
        when(courseRepository.findByCourseCode("CS102")).thenReturn(Optional.of(other));

        assertThatThrownBy(() -> courseService.updateCourse(1L, updateRequest))
                .isInstanceOf(DuplicateCourseCodeException.class);

        verify(courseRepository, never()).save(any());
    }
}
