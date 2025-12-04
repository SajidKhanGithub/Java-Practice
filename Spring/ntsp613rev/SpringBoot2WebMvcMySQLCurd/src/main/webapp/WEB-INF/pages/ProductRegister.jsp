<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h2>PRODUCTS REGISTER PAGE</h2>
<form action="save" method="post">
<pre>
CODE : <input type="text" name="prodCode"/>
COST : <input type="text" name="prodCost"/>
TYPE : <select name="prodType">
			<option value="">--select--</option>
			<option value="HIGH">HIGH</option>
			<option value="MID">MID</option>
			<option value="LOW">LOW</option>
		</select>
NOTE : <textarea name="prodNote"></textarea>
<input type="submit" value="Create"/>
</pre>
</form>
${message }
</body>
</html>