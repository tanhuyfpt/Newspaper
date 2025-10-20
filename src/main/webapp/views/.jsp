<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>News Detail</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/views/style.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>
	<jsp:include page="./header/unregistered_header.jsp"></jsp:include>
	<jsp:include page="./nav/home_nav.jsp"></jsp:include>
	<section class="news-section">
		<div class="news">
			<h1>${news.title}</h1>
			<div>
				<img alt="lost.png" class="float-image"
					src="${pageContext.request.contextPath}/images/${categoryName}/${news.image}" />
				<p class="content">${news.content}</p>
				<p class="date-author">
					Views: ${news.viewCount} | <fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy" /> | <a href="#">${authorName}</a>
				</p>
			</div>
		</div>
		<div class="similar-news">
			<h1>Similar News</h1>
			<c:forEach var="similarNews" items="${similarNewsList}">
				<div class="medium-content-box">
					<c:url var="similarNewsUrl" value="/home/news-detail">
						<c:param name="newsId" value="${similarNews.id}"></c:param>
					</c:url>
					<c:url var="mediumImgUrl"
						value="/images/${fn:toLowerCase(similarNews.categoryId)}/${similarNews.image}">
					</c:url>
					<div class="medium-img">
						<img alt="lost.png" src="${mediumImgUrl}">
					</div>
					<div class="medium-text">
						<h3>${similarNews.title}</h3>
						<p>${fn:length(similarNews.content) > 400 ? fn:substring(similarNews.content,0,400) : similarNews.content}...</p>
						<div class="medium-text-info">
							<p>
								Views: ${similarNews.viewCount} | <fmt:formatDate value="${similarNews.postedDate}" pattern="dd/MM/yyyy" /> | <a href="#">${similarNews.authorId}</a>
							</p>
						</div>
					</div>
					<a href="${similarNewsUrl}" class="overlay-link"></a>
				</div>
			</c:forEach>
		</div>
	</section>
	<jsp:include page="./footer/footer.jsp"></jsp:include>
</body>
</html>