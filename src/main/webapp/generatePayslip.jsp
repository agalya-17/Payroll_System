<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet"  method="post">
<input type="hidden" name="operation" value="generate">
Employee ID:
<input type="text" name="empid"><br><br>
Month:
<input type="text" name="month"><br><br>
Year:
<input type="text" name="year"><br><br>
Basic:
<input type="text" name="basic"><br><br>
Commutation:
<input type="text" name="commutation"><br><br>
HRAllowance:
<input type="text" name="hr"><br><br>
<button type="submit" name="operation" value="generate">generate</button>
</form>
</body>
</html>