<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.wipro.payroll.bean.PayslipBean"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Employee</title>
</head>
<body>

<%
	PayslipBean _payslipbean = (PayslipBean) request.getAttribute("_payslipbean");
	%>

	<%
	if (_payslipbean != null) {
	%>

	<h2>Payslip Details</h2>

<table border="1">

<tr>
    <th>Employee ID</th>
    <th>Month</th>
    <th>Year</th>
    <th>Basic Salary</th>
    <th>Commutation</th>
    <th>HR Allowance</th>
    <th>Provident Fund</th>
    <th>Total Salary</th>
    <th>Income Tax</th>
    <th>Payable Amount</th>
</tr>

<tr>
    <td><%= _payslipbean.getEmpid() %></td>
    <td><%= _payslipbean.getMonth() %></td>
    <td><%= _payslipbean.getYear() %></td>
    <td><%= _payslipbean.getBasic() %></td>
    <td><%= _payslipbean.getCommutation() %></td>
    <td><%= _payslipbean.getHrAllowance() %></td>
    <td><%= _payslipbean.getProvidentFund() %></td>
    <td><%= _payslipbean.getTotalSalary() %></td>
    <td><%= _payslipbean.getIncomeTax() %></td>
    <td><%= _payslipbean.getPayableAmount() %></td>
</tr>

</table>

<br>


	<%
	} else {
	%>

	<h2 align="center">Employee Not Found</h2>


	<%
	}
	%>
		<a href="menu.html">Go Back</a>
	

</body>
</html>