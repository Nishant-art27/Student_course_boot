package com.sst.studentcourse.dto;

public class StudentCourseDTO {

    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String branch;
    private Long courseId;
    private String courseName;
    private String courseCode;
    private String instructor;

    public StudentCourseDTO(Long studentId, String studentName, String studentEmail,
                             String branch, Long courseId, String courseName,
                             String courseCode, String instructor) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.branch = branch;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.instructor = instructor;
    }

    // Getters
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getStudentEmail() { return studentEmail; }
    public String getBranch() { return branch; }
    public Long getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public String getInstructor() { return instructor; }
}
