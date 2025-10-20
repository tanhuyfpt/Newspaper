<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<section class="table-section">
	<form class="form" action="${pageContext.request.contextPath}/admin/newsletter?page=newsletter" method="post">
		<table class="table" cellspacing="10">
			<thead>
				<tr>
					<th>No.</th>
					<th>Email</th>
					<th>Enabled</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="newsletter" items="${newsletterList}" varStatus="status">
					<tr>
						<td>${status.count}</td>
						<td>${newsletter.email}</td>
						<td>
							<select name="enabled${newsletter.email}">
									<option value="enabled" ${newsletter.enabled ? 'selected' : ''}>Enabled</option>
									<option value="disabled" ${!newsletter.enabled ? 'selected' : ''}>Disabled</option>
							</select>
						</td>
						<td><input type="checkbox" name="checkbox" value="${newsletter.email}" ${checkAll ? 'checked' : ''} /></td>
					</tr>
				</c:forEach>
				<tr>
					<td></td>
					<td><input class="email-input" name="email" type="text"/></td>
					<td>
						<select name="enabled">
								<option value="enabled">Enabled</option>
								<option value="disabled">Disabled</option>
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