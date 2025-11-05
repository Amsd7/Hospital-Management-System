<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Doctor</title>
</head>
<body>
<h2>Add New Doctor</h2>
<form action="saveDoctor" method="post">
    <label>Name:</label>
    <input type="text" name="name" required><br><br>
    <label>Specialization:</label>
    <input type="text" name="specialization" required><br><br>
    <input type="submit" value="Save">
</form>
<br>
<a href="doctors">Back</a>
</body>
</html>
