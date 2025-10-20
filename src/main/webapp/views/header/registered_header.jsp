<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.fpoly.news.util.XAuth" %>
<header>
	<h1>
		THE DAILY <span>NEWS</span>
	</h1>
	<div class="container-h1">
		<a href="${pageContext.request.contextPath}/home?page=home">Logout</a>
	</div>
	<div class="container-h2">
		<a>${XAuth.user.fullname}</a> | <a>${XAuth.user.role == true ? 'Admin' : 'Author'}</a>
	</div>
</header>