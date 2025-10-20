<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<section class="lockin-section">
	<form class="lockin-form" enctype="multipart/form-data" method="post">
		<div class="input-select">
			<div class="preview-img"><img id="previewImg" alt="lost.png" src=""/></div>
			<div><label>Id</label><input type="text" name="id" value="${lockinNews.id == null ? lastNewsId : lockinNews.id}" readonly></div>
			<div><label>Posted Date</label><input type="text" name="postedDate" value="<fmt:formatDate value="${lockinNews.postedDate == null ? now : lockinNews.postedDate}" pattern="dd/MM/yyyy" />" readonly></div>
			<div><label>Image Name</label><input id="imageName" type="text" name="imageName" value="${lockinNews.image}" readonly></div>
			<div><label>AuthorId</label><input type="text" name="authorId" value="${lockinNews.authorId}"></div>
			<div><label>View Count</label><input type="text" name="viewCount" value="${lockinNews.viewCount == null ? 0 : lockinNews.viewCount}" readonly></div>
			<div><label>Category</label>
				<select id="categorySelect" name="categoryId">
					<c:forEach var="category" items="${categoryList}">
						<option value="${category.id}" ${lockinNews.categoryId == category.id ? 'selected' : '' }>${category.name}</option>
					</c:forEach>
				</select>
			</div>
			<div><label>Breaking News</label>
				<select name="home">
					<option value="true" ${lockinNews.home ? 'selected' : ''}>Yes</option>
					<option value="false" ${!lockinNews.home ? 'selected' : ''}>No</option>
				</select>
			</div>
			<div><label>Image</label><input id="fileInput" type="file" name="image"></div>
		</div>
		<div class="text-area">
			<div><label>Title</label></div>
			<textarea name="title" rows="2" cols="100">${lockinNews.title}</textarea>
			<div><label>Content</label></div>
			<textarea name="content" rows="30" cols="100">${lockinNews.content}</textarea>			
		</div>
		<div>
			<button type="submit" formaction="${pageContext.request.contextPath}/admin/create?page=news">Create</button>
			<button type="submit" formaction="${pageContext.request.contextPath}/admin/update?page=news">Update</button>
			<button type="submit" formaction="${pageContext.request.contextPath}/admin/delete?page=news">Delete</button>
			<button type="submit" formaction="${pageContext.request.contextPath}/admin/clear?page=lockin">Clear</button>
		</div>
	</form>
</section>