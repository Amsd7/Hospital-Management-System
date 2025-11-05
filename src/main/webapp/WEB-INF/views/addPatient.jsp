<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Patient</title>
</head>
<body>
<h2>Add New Patient</h2>
<form action="savePatient" method="post">
    <label>Name:</label>
    <input type="text" name="name" required><br><br>
    <label>Age:</label>
    <input type="number" name="age" required><br><br>
    <label>Gender:</label>
    <select name="gender">
        <option>Male</option>
        <option>Female</option>
        <option>Other</option>
    </select><br><br>
    <input type="submit" value="Save">
</form>
<br>
<a href="patients">Back</a>
</body>
</html>
