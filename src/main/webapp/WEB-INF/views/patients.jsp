<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<!DOCTYPE html>
<html>
<head>
    <title>Patients</title>
</head>
<body>
<h2>Patient List</h2>
<a href="addPatient">Add New Patient</a>
<hr>
<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Age</th>
        <th>Gender</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="patient" items="${patients}">
        <tr>
            <td>${patient.id}</td>
            <td>${patient.name}</td>
            <td>${patient.age}</td>
            <td>${patient.gender}</td>
            <td>
				<a href="deletePatient?id=${patient.id}">Delete</a>

            </td>
        </tr>
    </c:forEach>
</table>
<br>
<a href="<c:url value='/hospital/' />">Back to Home</a>

</body>
</html>
