<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>${student.id != null ? 'Edit' : 'Add'} Student</title>
    <link rel="stylesheet" href="<c:url value='/static/css/style2.css'/>">
</head>
<body>
<h1>${student.id != null ? 'Edit' : 'Add New'} Student</h1>

<form action="${student.id != null ? '/students/'.concat(student.id) : '/students'}" method="post">
    <div class="form-group">
        <label for="firstName">First Name:</label>
        <input type="text" id="firstName" name="firstName" value="${student.firstName}" required>
    </div>

    <div class="form-group">
        <label for="lastName">Last Name:</label>
        <input type="text" id="lastName" name="lastName" value="${student.lastName}" required>
    </div>

    <div class="form-group">
        <label for="email">Email:</label>
        <input type="email" id="email" name="email" value="${student.email}" required>
    </div>

    <div class="form-group">
        <label for="age">Age:</label>
        <input type="number" id="age" name="age" value="${student.age}" min="1" max="150">
    </div>

    <div class="form-group">
        <label for="major">Major:</label>
        <input type="text" id="major" name="major" value="${student.major}">
    </div>

    <button type="submit" class="btn btn-primary">
        ${student.id != null ? 'Update' : 'Create'} Student
    </button>
    <a href="/students" class="btn btn-secondary">Cancel</a>
</form>
</body>
</html>