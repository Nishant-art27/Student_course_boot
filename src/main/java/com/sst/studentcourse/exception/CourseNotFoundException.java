package com.sst.studentcourse.exception;

public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(String message) { super(message); }
}
