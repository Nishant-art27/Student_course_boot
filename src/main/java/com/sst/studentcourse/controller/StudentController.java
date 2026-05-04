package com.sst.studentcourse.controller;

import com.sst.studentcourse.entity.Student;
import com.sst.studentcourse.exception.DuplicateEmailException;
import com.sst.studentcourse.exception.StudentNotFoundException;
import com.sst.studentcourse.service.StudentService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // ── LIST ALL STUDENTS ─────────────────────────────────────
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("pageTitle", "All Students");
        return "student/list";
    }

    // ── SHOW ADD FORM ─────────────────────────────────────────
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Add New Student");
        model.addAttribute("formAction", "/students/add");
        return "student/form";
    }

    // ── HANDLE ADD SUBMISSION ─────────────────────────────────
    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("student") Student student,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Student");
            model.addAttribute("formAction", "/students/add");
            return "student/form";
        }

        try {
            studentService.addStudent(student);
            redirectAttributes.addFlashAttribute("successMessage",
                "Student '" + student.getName() + "' added successfully!");
            return "redirect:/students";

        } catch (DuplicateEmailException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Add New Student");
            model.addAttribute("formAction", "/students/add");
            return "student/form";
        }
    }

    // ── SHOW EDIT FORM ────────────────────────────────────────
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            Student student = studentService.getStudentById(id);
            model.addAttribute("student", student);
            model.addAttribute("pageTitle", "Edit Student");
            model.addAttribute("formAction", "/students/edit/" + id);
            model.addAttribute("isEdit", true);
            return "student/form";

        } catch (StudentNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/students";
        }
    }

    // ── HANDLE UPDATE SUBMISSION ──────────────────────────────
    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Student");
            model.addAttribute("formAction", "/students/edit/" + id);
            model.addAttribute("isEdit", true);
            return "student/form";
        }

        try {
            studentService.updateStudent(id, student);
            redirectAttributes.addFlashAttribute("successMessage",
                "Student updated successfully!");
            return "redirect:/students";

        } catch (DuplicateEmailException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Student");
            model.addAttribute("formAction", "/students/edit/" + id);
            model.addAttribute("isEdit", true);
            return "student/form";
        }
    }

    // ── VIEW ENROLLMENTS (JOIN query result) ──────────────────
    @GetMapping("/enrollments")
    public String viewEnrollments(Model model) {
        model.addAttribute("enrollments", studentService.getStudentCourseEnrollments());
        model.addAttribute("pageTitle", "Student-Course Enrollments");
        return "student/enrollments";
    }
}
