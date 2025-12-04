<%@ page isELIgnored="false"%>
<%@ taglib prefix = "c"  uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h2>WELCOME TO RESULT PAGE</h2>
Data is : ${emps }  
<hr/>
<table border = "1">
<tr>
		<th>Id</th>
		<th>Name</th>
		<th>Salary</th>
</tr>
<c:forEach items="${emps }" var="ob">
<tr>
		<td>${ob.empId }</td>
		<td>${ob.empName }</td>
		<td>${ob.empSal }</td>
</tr>
</c:forEach>
</table>
</body>
</html>