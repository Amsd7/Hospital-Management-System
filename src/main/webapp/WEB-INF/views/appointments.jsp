<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Appointments</title>
</head>
<body>
<h2>Appointment List</h2>
<a href="bookAppointment">Book Appointment</a>
<hr>
<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Date</th>
        <th>Time</th>
        <th>Patient ID</th>
        <th>Doctor ID</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="a" items="${appointments}">
        <tr>
            <td>${a.id}</td>
            <td>${a.date}</td>
            <td>${a.time}</td>
            <td>${a.patientId}</td>
            <td>${a.doctorId}</td>
            <td>
                <a href="deleteAppointment?id=${a.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
<br>
<a href="/hospital/">Back to Home</a>
</body>
</html>
