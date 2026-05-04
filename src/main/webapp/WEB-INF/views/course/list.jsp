<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Courses | Student-Course Manager</title>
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

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="page-header">
        <h1>All Courses</h1>
        <a href="${pageContext.request.contextPath}/courses/add" class="btn btn-primary">
            + Add Course
        </a>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Course Name</th>
                        <th>Code</th>
                        <th>Credits</th>
                        <th>Instructor</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${empty courses}">
                            <tr>
                                <td colspan="6">
                                    <div class="empty-state">
                                        <p>No courses found. Add one!</p>
                                    </div>
                                </td>
                            </tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="course" items="${courses}" varStatus="status">
                                <tr>
                                    <td>${status.count}</td>
                                    <td><strong>${course.name}</strong></td>
                                    <td><span class="badge badge-purple">${course.courseCode}</span></td>
                                    <td><span class="badge badge-blue">${course.credits} credits</span></td>
                                    <td>${course.instructor}</td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/courses/edit/${course.id}"
                                           class="btn btn-warning btn-sm">Edit</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </div>

</div>
</body>
</html>
