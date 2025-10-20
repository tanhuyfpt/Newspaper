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
	<section class="change-password-section">
		<form class="form-change-password" method="post" action="${pageContext.request.contextPath}/cpassword">
			<div><label>Id</label><input type="text" name="id"></div>
			<div><label>Current Password</label><input type="text" name="currentPassword"></div>
			<div><label>New Password</label><input type="text" name="newPassword"></div>
			<div><label>Comfirm Password</label><input type="text" name="comfirmPassword"></div>
			<div>
				<button type="submit">Submit</button>
			</div>
			<div><label>${message}</label></div>
		</form>
	</section>
	<jsp:include page="./footer/footer.jsp"></jsp:include>
</body>
</html>