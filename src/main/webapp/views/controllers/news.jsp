<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<section class="table-section">
	<form class="form" method="post">
		<div class="update-delete">
			<select name="category">
				<option value="all" ${categorySelection == 'all' ? 'selected' : ''}>All Category</option>
				<c:forEach var="category" items="${categoryList}">
					<option value="${category.id}" ${categorySelection == category.id ? 'selected' : ''}>${category.name}</option>
				</c:forEach>
			</select>
			<input type="submit" name="action" value="Filter" formaction="${pageContext.request.contextPath}/filter?page=news"/> 
			<input type="text" name="search" value="News Id or Author Id"/> 
			<input type="submit" name="action" value="Search"  formaction="${pageContext.request.contextPath}/search?page=news"/> 
			<input type="submit" name="action" value="Lock In"  formaction="${pageContext.request.contextPath}/lockin?page=lockin"/>
		</div>
		<table class="table" cellspacing="10">
			<thead>
				<tr>
					<th>No.</th>
					<th>Id</th>
					<th>Title</th>
					<th>Posted Date</th>
					<th>Author</th>
					<th>View Count</th>
					<th>Category</th>
					<th>Headline</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="news" items="${newsList}" varStatus="status">
					<tr>
						<td>${status.count}</td>
						<td>${news.id}</td>
						<td class="title" >${news.title}</td>
						<td>${news.postedDate}</td>
						<td>${news.authorId}</td>
						<td>${news.viewCount}</td>
						<td>${news.categoryId}</td>
						<td>${news.home ? '✔' : ''}</td>
						<td><input type="radio" name="radio" value="${news.id}"/></td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</form>
</section>