<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">
<tr>
<th>Book Name</th>
<th>Book Price</th>
<th>Author's Name</th>
<th>Author's Gender</th>
<th>Mode Of Payment</th>
<th>Time Taken</th>
</tr>

<c:forEach items="${BooksList}" var="bl">
<tr>
<td>${bl.name }</td>
<td>${bl.price }</td>
<td>${bl.nameOfAuthor }</td>
<td>${bl.authorGender }</td>
<td>${bl.priceMode }</td>
<td>${bl.takentime }</td>
</tr>
</c:forEach>
</table>
<a href="defaultPage">Go Back</a>
</body>
</html>