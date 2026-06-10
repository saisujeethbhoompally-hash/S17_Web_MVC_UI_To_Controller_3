<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form:form action="savedBookData" modelAttribute="booksEntity" method="POST">
<table>

<tr>
<td>Book Name : </td>
<td>
<form:input path="name"></form:input>
</td>
</tr>

<tr>
<td>Book Price : </td>
<td>
<form:input path="price"></form:input>
</td>
</tr>

<tr>
<td>Author's Name : </td>
<td>
<form:input path="nameOfAuthor"></form:input>
</td>
</tr>

<tr>
<td>Author's Gender : </td>
<td>
<form:radiobutton path="authorGender" value="MALE" label="MALE"/>
<form:radiobutton path="authorGender" value="FEMALE" label="FEMALE"/>
</td>
</tr>

<tr>
<td>Mode Of Payment : </td>
<td>
<form:select path="priceMode">
<form:option value="Online" label="Online"></form:option>
<form:option value="Hard Cash" label="Hard Cash"></form:option>
<form:option value="" label="--select--"></form:option>
</form:select>
</td>
</tr>

<tr>
<td>Time Taken : </td>
<td>
<form:checkbox path="takentime" value="Morning" label="Morning"/>
<form:checkbox path="takentime" value="Afternoon" label="Afternoon"/>
<form:checkbox path="takentime" value="Evening" label="Evening"/>
</td>
</tr>

<tr>
<td></td>
<td>
<input type="SUBMIT" value="SUBMIT">
</td>
</tr>

<tr>
<td>
<a href="viewBooksList">View All Books</a>
</td>
</tr>
</table>
</form:form>
</body>
</html>