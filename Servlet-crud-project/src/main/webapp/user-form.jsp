<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User Management Application</title>
<link rel="stylesheet" type="text/css" href="form.css">
</head>
<body>
	<div>
		<div class="nav-bar">
			<h1>User Management Application</h1>
		</div>
		<div class="user-form">
			<c:if test="${user!=null}">
				<form action="update" method="post" class="form">
			</c:if>
			<c:if test="${user==null} ">
				<form action="insert" method="post" class="form">
			</c:if>

			<h2 id="title">User-Form</h2>

			<c:if test="${user!=null}">
				<label for="id">ID</label>
				<input type="hidden" id="id" value="< c:out value=" ${user.id }" />">
			 </c:if>

			<fieldset>
				<label for="name">Name</label> <input type="text"
					placeholder="Enter name" id="name"
					value="<c:out value="${user.name}"/>">
			</fieldset>

			<fieldset>
				<label for="email">Email</label> <input type="email"
					placeholder="Enter Email" id="email"
					value="<c:out value="${user.email}" />">
			</fieldset>
			
			<fieldset>
				<label for="country">Country</label> <input type="text"
					placeholder="Enter Country" id="country" value="< c:out value=" ${user.country}"/>">
			</fieldset>
			</form>
		</div>
	</div>
</body>
</html>