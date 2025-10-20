<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/views/style.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>
	<jsp:include page="./header/unregistered_header.jsp"></jsp:include>
	<jsp:include page="./nav/home_nav.jsp"></jsp:include>
	<section class="home-section">
		<div class="left-side">
			<div class="breaking-news">
				<div>
					<h2>${homeTitle}</h2>
				</div>
				<c:forEach var="news" items="${newsList}">
					<c:url var="headlineUrl" value="/home/news-detail">
						<c:param name="newsId" value="${news.id}"></c:param>
					</c:url>
					<c:url var="headlineImgUrl"
						value="/images/${fn:toLowerCase(news.categoryId)}/${news.image}" />
					<div class="large-content-box">
						<div class="large-link">
							<div class="large-image">
								<img alt="lost.png" src="${headlineImgUrl}">
							</div>
							<div class="large-text">
								<h3>${news.title}</h3>
								<p>${fn:length(news.content) > 300 ? fn:substring(news.content,0,300) : news.content}...</p>
								<a href="${headlineUrl}" class="overlay-link"></a>
							</div>
						</div>
						<div class="large-text-info">
							<p>
								Views: ${news.viewCount} | 
								<fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy" />
								| <a href="hello.jsp">${news.authorId}</a>
							</p>
						</div>
					</div>
				</c:forEach>
			</div>
		</div>
		<div class="right-side">
			<div class="top-five">
				<div>
					<h2>Top 5 most viewed</h2>
				</div>
				<c:forEach var="news" items="${topFiveMostViewList}">
					<c:url var="mostViewedUrl" value="/home/news-detail">
						<c:param name="newsId" value="${news.id}"></c:param>
					</c:url>
					<c:url var="mostViewedImgUrl"
						value="/images/${fn:toLowerCase(news.categoryId)}/${news.image}" />
					<div class="content-box">
						<div class="image">
							<img alt="lost.png" src="${mostViewedImgUrl}" />
						</div>
						<div class="text">
							<h3>${news.title}</h3>
							<p>${fn:length(news.content) > 100 ? fn:substring(news.content,0,100) : news.content}...</p>
							<div class="text-info">
								<p>
									Views: ${news.viewCount} | 
									<fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy" />
									| <a href="hello.jsp">${news.authorId}</a>
								</p>
							</div>
						</div>
						<a href="${mostViewedUrl}" class="overlay-link"></a>
					</div>
				</c:forEach>
			</div>
			<div class="top-five">
				<div>
					<h2>Top 5 recent update</h2>
				</div>
				<c:forEach var="news" items="${topFiveRecentUpdateList}">
					<c:url var="recentUpdateUrl" value="/home/news-detail">
						<c:param name="newsId" value="${news.id}"></c:param>
					</c:url>
					<c:url var="recentUpdateImgUrl"
						value="/images/${fn:toLowerCase(news.categoryId)}/${news.image}" />
					<div class="content-box">
						<div class="image">
							<img alt="lost.png" src="${recentUpdateImgUrl}" />
						</div>
						<div class="text">
							<h3>${news.title}</h3>
							<p>${fn:length(news.content) > 100 ? fn:substring(news.content,0,100) : news.content}...</p>
							<div class="text-info">
								<p>
									Views: ${news.viewCount} | 
									<fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy" />
									| <a href="hello.jsp">${news.authorId}</a>
								</p>
							</div>
						</div>
						<a href="${recentUpdateUrl}" class="overlay-link"></a>
					</div>
				</c:forEach>
			</div>
			<div class="top-five">
				<div>
					<h2>Top 5 recent watched</h2>
				</div>
				<c:forEach var="news" items="${topFiveRecentWatchedList}">
					<c:url var="recentWatchedUrl" value="/home/news-detail">
						<c:param name="newsId" value="${news.id}"></c:param>
					</c:url>
					<c:url var="recentWatchedImgUrl"
						value="/images/${fn:toLowerCase(news.categoryId)}/${news.image}" />
					<div class="content-box">
						<div class="image">
							<img alt="lost.png" src="${recentWatchedImgUrl}" />
						</div>
						<div class="text">
							<h3>${news.title}</h3>
							<p>${fn:length(news.content) > 100 ? fn:substring(news.content,0,100) : news.content}...</p>
							<div class="text-info">
								<p>
									Views: ${news.viewCount} | 
									<fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy" />
									| <a href="hello.jsp">${news.authorId}</a>
								</p>
							</div>
						</div>
						<a href="${recentWatchedUrl}" class="overlay-link"></a>
					</div>
				</c:forEach>
			</div>
			<div class="newsletter">
				<form action="${pageContext.request.contextPath}/home" class="newsletter-form" method="post">
					<input name="email" class="txtNewsletter" type="text" value="Enter your email here"> 
					<input name="action" class="btnNewsletter" type="submit" value="Submit">
				</form>
			</div>
		</div>
	</section>
	<jsp:include page="./footer/footer.jsp"></jsp:include>
</body>
</html>