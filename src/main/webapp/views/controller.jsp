<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="com.fpoly.news.util.XAuth" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lock In</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/views/style.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>
	<jsp:include page="./header/registered_header.jsp"/>
	<c:choose>
		<c:when test="${XAuth.user.role != true}">
			<jsp:include page="./nav/user_nav.jsp"/>
		</c:when>
		<c:otherwise>
			<jsp:include page="./nav/admin_nav.jsp"/>
		</c:otherwise>
	</c:choose>
	<c:choose>
		<c:when test="${param.page=='lockin'}">
			<jsp:include page="./controllers/lockin.jsp"></jsp:include>
		</c:when>
		<c:when test="${param.page=='news'}">
			<jsp:include page="./controllers/news.jsp"></jsp:include>
		</c:when>
		<c:when test="${param.page=='user'}">
			<jsp:include page="./controllers/user.jsp"></jsp:include>
		</c:when>
		<c:when test="${param.page=='category'}">
			<jsp:include page="./controllers/category.jsp"></jsp:include>
		</c:when>
		<c:when test="${param.page=='newsletter'}">
			<jsp:include page="./controllers/newsletter.jsp"></jsp:include>
		</c:when>
		<c:otherwise>
			<jsp:include page="./controllers/lockin.jsp"></jsp:include>
		</c:otherwise>
	</c:choose>
	<jsp:include page="./footer/footer.jsp"/>
	<script>
	    const fileInput = document.getElementById("fileInput");
	    const previewImg = document.getElementById("previewImg");
		
	    
	    const imageName = document.getElementById("imageName").value;
	    const categorySelect = document.getElementById("categorySelect");
	    const categoryName = categorySelect.options[categorySelect.selectedIndex].text;
	    const imagePath = "./images/" + categoryName.toLowerCase() + "/" + imageName;
	    previewImg.src = imagePath;
	    
	    
	    
	    // Using the practice bellow allows you to avoid messing with directory
	    // It will display the file immediately when the choose file button being hit
	    
	    //embed the function into the choose file button, it will get trigger when button being hit
	    fileInput.addEventListener("change", function (event) {
	        // get the file from input
	        const file = event.target.files[0];
	        // if found a file then
	        if (file) {
	        	//get the file name
	        	document.getElementById("imageName").value = file.name;
	            // create a file reader
	            const reader = new FileReader();
	            // tell it when done reading the file, put it into img src
	            reader.onload = function (e) {
	                previewImg.src = e.target.result;
	            };
	            // finally, allow it to start reading the file
	            reader.readAsDataURL(file);
	        } else {
	            // If no file was found
	            previewImg.src = "";
	        }
	    });
	</script>
</body>