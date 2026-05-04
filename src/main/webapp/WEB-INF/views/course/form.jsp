<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${pageTitle} | Student-Course Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/views/style.css">
</head>
<body>

<nav class="navbar">
    <a href="${pageContext.request.contextPath}/" class="navbar-brand">🎓 Student-Course Manager</a>
    <div class="navbar-links">
        <a href="${pageContext.request.contextPath}/students">Students</a>
        <a href="${pageContext.request.contextPath}/courses">Courses</a>
        <a href="${pageContext.request.contextPath}/students/enrollments">Enrollments</a>
    </div>
</nav>

<div class="container">

    <div class="page-header">
        <h1>${pageTitle}</h1>
        <a href="${pageContext.request.contextPath}/courses" class="btn btn-primary">← Back</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="form-card">
        <form:form action="${pageContext.request.contextPath}${formAction}"
                   method="post" modelAttribute="course">

            <div class="form-group">
                <label for="name">Course Name</label>
                <form:input path="name" id="name" placeholder="e.g. Data Structures & Algorithms" />
                <form:errors path="name" cssClass="form-error" />
            </div>

            <div class="form-group">
                <label for="courseCode">Course Code</label>
                <form:input path="courseCode" id="courseCode" placeholder="e.g. CS101" />
                <form:errors path="courseCode" cssClass="form-error" />
            </div>

            <div class="form-group">
                <label for="credits">Credits</label>
                <form:select path="credits" id="credits">
                    <form:option value="" label="-- Select Credits --" />
                    <form:option value="1" label="1 Credit" />
                    <form:option value="2" label="2 Credits" />
                    <form:option value="3" label="3 Credits" />
                    <form:option value="4" label="4 Credits" />
                </form:select>
                <form:errors path="credits" cssClass="form-error" />
            </div>

            <div class="form-group">
                <label for="instructor">Instructor Name</label>
                <form:input path="instructor" id="instructor" placeholder="e.g. Dr. Arjun Mehta" />
                <form:errors path="instructor" cssClass="form-error" />
            </div>

            <button type="submit" class="btn btn-success" style="width:100%; justify-content:center;">
                ${isEdit ? 'Update Course' : 'Add Course'}
            </button>

        </form:form>
    </div>

</div>
</body>
</html>
