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
        <a href="${pageContext.request.contextPath}/students" class="btn btn-primary">← Back</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="form-card">
        <form:form action="${pageContext.request.contextPath}${formAction}"
                   method="post" modelAttribute="student">

            <div class="form-group">
                <label for="name">Full Name</label>
                <form:input path="name" id="name" placeholder="e.g. Aarav Sharma" />
                <form:errors path="name" cssClass="form-error" />
            </div>

            <div class="form-group">
                <label for="email">Email Address</label>
                <form:input path="email" id="email" placeholder="e.g. aarav@sst.edu" />
                <form:errors path="email" cssClass="form-error" />
            </div>

            <div class="form-group">
                <label for="branch">Branch</label>
                <form:select path="branch" id="branch">
                    <form:option value="" label="-- Select Branch --" />
                    <form:option value="CSE" label="Computer Science (CSE)" />
                    <form:option value="ECE" label="Electronics (ECE)" />
                    <form:option value="ME"  label="Mechanical (ME)" />
                    <form:option value="CE"  label="Civil (CE)" />
                </form:select>
                <form:errors path="branch" cssClass="form-error" />
            </div>

            <div class="form-group">
                <label for="yearOfStudy">Year of Study</label>
                <form:select path="yearOfStudy" id="yearOfStudy">
                    <form:option value="" label="-- Select Year --" />
                    <form:option value="1" label="1st Year" />
                    <form:option value="2" label="2nd Year" />
                    <form:option value="3" label="3rd Year" />
                    <form:option value="4" label="4th Year" />
                </form:select>
                <form:errors path="yearOfStudy" cssClass="form-error" />
            </div>

            <button type="submit" class="btn btn-success" style="width:100%; justify-content:center;">
                ${isEdit ? 'Update Student' : 'Add Student'}
            </button>

        </form:form>
    </div>

</div>
</body>
</html>
