<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User Management Application</title>
<link rel="stylesheet" type="text/css" href="user-list.css">

</head>

<body>
	<div>
		<div class="nav-bar">
		

			<h1>User Management Application</h1>
		</div>
		<div class="inner-div">
			<div class="inner-header">
				<button>Add New User</button>
				<h1>List Of Users</h1>
			</div>


			<div class="table">
				<table>
					<thead>
						<tr>
							<th>Id</th>
							<th>Name</th>
							<th>Email</th>
							<th>Country</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="user" items="${users}">
							<tr>
								<td><c:out value="${user.id}" /></td>
								<td><c:out value="${user.name}" /></td>
								<td><c:out value="${user.email}" /></td>
								<td><c:out value="${user.country}" /></td>
								<td class="td-button"><a
									href="edit?id=<c:out value="${user.id}" />">
										<button>Edit</button>
								</a></td>
								<td class="td-button"><a
									href="delete?id=<c:out value="${user.id}" />">
										<button>Delete</button>
								</a></td>
							</tr>
						</c:forEach>

					</tbody>


				</table>
			</div>
		</div>
	</div>
</body>

</html>