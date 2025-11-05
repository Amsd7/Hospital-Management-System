<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Appointment</title>
</head>
<body>
<h2>Book New Appointment</h2>
<form action="saveAppointment" method="post">
    <label>Date:</label>
    <input type="date" name="date" required><br><br>
    <label>Time:</label>
    <input type="time" name="time" required><br><br>

    <label>Patient:</label>
    <select name="patientId" required>
        <option value="">Select Patient</option>
        <c:forEach var="p" items="${patients}">
            <option value="${p.id}">${p.name}</option>
        </c:forEach>
    </select><br><br>

    <label>Doctor:</label>
    <select name="doctorId" required>
        <option value="">Select Doctor</option>
        <c:forEach var="d" items="${doctors}">
            <option value="${d.id}">${d.name} - ${d.specialization}</option>
        </c:forEach>
    </select><br><br>

    <input type="submit" value="Book Appointment">
</form>
<br>
<a href="appointments">Back</a>
</body>
</html>
