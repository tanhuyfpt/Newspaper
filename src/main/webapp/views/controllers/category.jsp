<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<section class="table-section">
	<form class="form" action="${pageContext.request.contextPath}/admin/category?page=category" method="post">
		<table class="table" cellspacing="10">
			<thead>
				<tr>
					<th>No.</th>
					<th>Id</th>
					<th>Name</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="category" items="${categoryList}" varStatus="status">
					<tr>
						<td>${status.count}</td>
						<td>${category.id}</td>
						<td><input class="categoryname" name="name${category.id}" type="text" value="${category.name}" /></td>
						<td><input type="checkbox" name="checkbox" value="${category.id}" ${checkAll ? 'checked' : ''} /></td>
					</tr>
				</c:forEach>
				<tr>
					<td></td>
					<td><input class="categoryid" name="id" type="text" value="${newCategoryId}"/></td>
					<td><input class="categoryname" name="name" type="text" ></td>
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