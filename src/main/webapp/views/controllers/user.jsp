<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<section class="table-section">
	<form class="form" action="${pageContext.request.contextPath}/admin/user?page=user" method="post">
		<table class="table" cellspacing="10">
			<thead>
				<tr>
					<th>No.</th>
					<th>Id</th>
					<th>Password</th>
					<th>Fullname</th>
					<th>Birthday</th>
					<th>Gender</th>
					<th>Mobile</th>
					<th>Email</th>
					<th>Role</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="user" items="${userList}" varStatus="status">
					<tr>
						<td>${status.count}</td>
						<td>${user.id}</td>
						<td><input class="password" name="password${user.id}" type="text" value="${user.password}" /></td>
						<td><input class="fullname" name="fullname${user.id}" type="text" value="${user.fullname}" /></td>
						<td><input class="birthday" name="birthday${user.id}" type="text" value="<fmt:formatDate value='${user.birthday}' pattern='dd/MM/yyyy'/>" /></td>
						<td>
							<select name="gender${user.id}">
									<option value="male" ${user.gender ? 'selected' : ''}>Male</option>
									<option value="female" ${!user.gender ? 'selected' : ''}>Female</option>
							</select>
						</td>
						<td><input class="mobile" name="mobile${user.id}" type="text" value="${user.mobile}" /></td>
						<td><input class="email" name="email${user.id}" type="text" value="${user.email}" /></td>
						<td>
							<select name="role${user.id}">
									<option value="admin" ${user.role ? 'selected' : ''}>Admin</option>
									<option value="user" ${!user.role ? 'selected' : ''}>User</option>
							</select>
						</td>
						<td><input type="checkbox" name="checkbox" value="${user.id}" ${checkAll ? 'checked' : ''} /></td>
					</tr>
				</c:forEach>
				<tr>
					<td></td>
					<td><input class="userid-input" name="id" type="text" value="${newUserId}"y readonl/></td>
					<td><input class="password" name="password" type="text"/></td>
					<td><input class="fullname" name="fullname" type="text"/></td>
					<td><input class="birthday" name="birthday" type="text"/></td>
					<td>
						<select name="gender">
								<option value="male">Male</option>
								<option value="female">Female</option>
						</select>
					</td>
					<td><input class="mobile" name="mobile" type="text"/></td>
					<td><input class="email" name="email" type="text"/></td>
					<td>
						<select name="role">
								<option value="admin">Admin</option>
								<option value="user">User</option>
						</select>
					</td>
				</tr>
			</tbody>
		</table>
		<div class="update-delete">
			<input type="text" name="search" value="Enter fullname or id"/> 
			<input type="submit" name="action" value="Search"/> 
			<input type="submit" name="action" value="Check All"/> 
			<input type="submit" name="action" value="Uncheck All"/>
			<input type="submit" name="action" value="Create"/>
			<input type="submit" name="action" value="Update"/> 
			<input type="submit" name="action" value="Delete"/>
		</div>
	</form>
</section>