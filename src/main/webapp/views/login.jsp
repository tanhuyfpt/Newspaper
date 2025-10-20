<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/views/style.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>
	<jsp:include page="./header/unregistered_header.jsp"></jsp:include>
	<jsp:include page="./nav/home_nav.jsp"></jsp:include>
	<section class="login-section">
		<form class="form-login" method="post" action="${pageContext.request.contextPath}/login">
			<div><label>Id</label><input type="text" name="id"></div>
			<div><label>Password</label><input type="password" name="password"></div>
			<div>
				<button type="submit">Login</button>
			</div>
			<div><label>${message}</label></div>
		</form>
	</section>
	<jsp:include page="./footer/footer.jsp"></jsp:include>
</body>
</html>