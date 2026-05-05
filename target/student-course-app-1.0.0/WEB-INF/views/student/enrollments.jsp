<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Enrollments | Student-Course Manager</title>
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
        <h1>Student-Course Enrollments</h1>
        <span class="badge badge-green" style="font-size:0.8rem; padding:0.4rem 1rem;">
            INNER JOIN Result
        </span>
    </div>

    <p style="margin-bottom:1rem; color:#718096; font-size:0.9rem;">
        Showing all students currently enrolled in at least one course (JPQL INNER JOIN).
    </p>

    <div class="card">
        <div class="table-responsive">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Student Name</th>
                        <th>Email</th>
                        <th>Branch</th>
                        <th>Course Name</th>
                        <th>Course Code</th>
                        <th>Instructor</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${empty enrollments}">
                            <tr>
                                <td colspan="7">
                                    <div class="empty-state">
                                        <p>No enrollments found.</p>
                                    </div>
                                </td>
                            </tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="e" items="${enrollments}" varStatus="status">
                                <tr>
                                    <td>${status.count}</td>
                                    <td><strong>${e.studentName}</strong></td>
                                    <td>${e.studentEmail}</td>
                                    <td><span class="badge badge-blue">${e.branch}</span></td>
                                    <td>${e.courseName}</td>
                                    <td><span class="badge badge-purple">${e.courseCode}</span></td>
                                    <td>${e.instructor}</td>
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
