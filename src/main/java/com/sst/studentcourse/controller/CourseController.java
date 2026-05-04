package com.sst.studentcourse.controller;

import com.sst.studentcourse.entity.Course;
import com.sst.studentcourse.exception.CourseNotFoundException;
import com.sst.studentcourse.exception.DuplicateCourseCodeException;
import com.sst.studentcourse.service.CourseService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // ── LIST ALL COURSES ──────────────────────────────────────
    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("pageTitle", "All Courses");
        return "course/list";
    }

    // ── SHOW ADD FORM ─────────────────────────────────────────
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("pageTitle", "Add New Course");
        model.addAttribute("formAction", "/courses/add");
        return "course/form";
    }

    // ── HANDLE ADD SUBMISSION ─────────────────────────────────
    @PostMapping("/add")
    public String addCourse(@Valid @ModelAttribute("course") Course course,
                            BindingResult bindingResult,
                            Model model,
                            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Course");
            model.addAttribute("formAction", "/courses/add");
            return "course/form";
        }

        try {
            courseService.addCourse(course);
            redirectAttributes.addFlashAttribute("successMessage",
                "Course '" + course.getName() + "' added successfully!");
            return "redirect:/courses";

        } catch (DuplicateCourseCodeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Add New Course");
            model.addAttribute("formAction", "/courses/add");
            return "course/form";
        }
    }

    // ── SHOW EDIT FORM ────────────────────────────────────────
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            Course course = courseService.getCourseById(id);
            model.addAttribute("course", course);
            model.addAttribute("pageTitle", "Edit Course");
            model.addAttribute("formAction", "/courses/edit/" + id);
            model.addAttribute("isEdit", true);
            return "course/form";

        } catch (CourseNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/courses";
        }
    }

    // ── HANDLE UPDATE SUBMISSION ──────────────────────────────
    @PostMapping("/edit/{id}")
    public String updateCourse(@PathVariable Long id,
                               @Valid @ModelAttribute("course") Course course,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Course");
            model.addAttribute("formAction", "/courses/edit/" + id);
            model.addAttribute("isEdit", true);
            return "course/form";
        }

        try {
            courseService.updateCourse(id, course);
            redirectAttributes.addFlashAttribute("successMessage",
                "Course updated successfully!");
            return "redirect:/courses";

        } catch (DuplicateCourseCodeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Course");
            model.addAttribute("formAction", "/courses/edit/" + id);
            model.addAttribute("isEdit", true);
            return "course/form";
        }
    }
}
