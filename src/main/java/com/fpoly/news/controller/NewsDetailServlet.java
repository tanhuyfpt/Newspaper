package com.fpoly.news.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import com.fpoly.news.dao.impl.CategoryDaoImpl;
import com.fpoly.news.dao.impl.NewsDaoImpl;
import com.fpoly.news.dao.impl.UserDaoImpl;
import com.fpoly.news.entity.News;

/**
 * Servlet implementation class NewsDetailServlet
 */
@WebServlet("/home/news-detail")
public class NewsDetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private String newsId;
    private boolean founded = false;
    
    private NewsDaoImpl newsDao = new NewsDaoImpl();
    private UserDaoImpl userDao = new UserDaoImpl();
    private CategoryDaoImpl categoryDao = new CategoryDaoImpl();

    List<News> similarNewsList;
    Queue<News> topFiveRecentWatchedList;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public NewsDetailServlet() {
	super();
	// TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	
	/*
	 * 	Đổ data lên nội dung
	 * Mã giả:
	 * 1. Lấy id của news được chuyển từ home.jsp
	 * 2. Tìm đối tượng News trong database bằng id của news
	 * 3. Tìm tên tên tác giả và tên loại bằng thuộc tính mã loại và thuộc tính mã tác giả trong đối tượng vừa tìm
	 * 4. Nhốt các thứ vừa tìm được lên attribute để news_detail.jsp bên dưới lấy được
	 * */
	newsId = request.getParameter("newsId");
	
	News news = newsDao.findById(newsId);
	news.setViewCount(news.getViewCount() + 1);
	newsDao.update(news);
	
	String authorName = userDao.findById(news.getAuthorId()).getFullname();
	String categoryName = categoryDao.findById(news.getCategoryId()).getName().toLowerCase();
	
	request.setAttribute("news", news);
	request.setAttribute("authorName", authorName);
	request.setAttribute("categoryName", categoryName);
	
	
	
	/*
	 * 	Đỗ data danh sách các tin có liên quan
	 * Mã giả:
	 * 1. Sử dụng mã loại của đối tượng trên để tìm 5 đối tượng có chung loại và không lấy đối tượng được sử dụng để tìm
	 * 2. Nhốt nó vô attribute để cho jsp bên dưới lấy được
	 * */
	similarNewsList = newsDao.findTopFiveSimilarNews(news.getCategoryId(), news.getId());
	
	request.setAttribute("similarNewsList", similarNewsList);
	
	
	
	/*	
	 * 	Thu thập các tin vừa xem 
	 * Chú thích: Queue là cái hàng đợi giống như đi mua cafe ở Highland vậy,
	 * ai mua xong thì dọt, nguyên 1 đám ở sau tiến lên 1 bước
	 * Mã giả:
	 * 1. Tạo đối tượng Session (Giống như localStorage trong javascript)
	 * 2. Lấy queue đã được nhốt từ lúc home servlet đang chạy
	 * 3. Nếu không có thì thêm cái danh sách liên kết đơn rỗng vô nếu không nó lỗi, có rồi thì thôi
	 * 4. Lập trong cái queue này, nếu id của đối tượng News tìm được ở trên đã có trong này thì không thêm gì vô hết
	 * 5. Nếu chưa có thì kiểm tra có 5 đối tượng trong đó hay khồng?
	 * 6. Nếu có 5 đối tượng thì thả cái đối tượng ở đầu queue ra và nhốt cái đối tượng News vừa tìm được vô cuối queue
	 * 7. Sau đó nhốt nguyên cái queue này vô lại session để cho home servlet nó lấy
	 * */
	HttpSession session = request.getSession();
	
	topFiveRecentWatchedList = session.getAttribute("topFiveRecentUpdateList") == null 
		? new LinkedList<>() 
		: (Queue<News>) session.getAttribute("topFiveRecentUpdateList");
	
	for (News n : topFiveRecentWatchedList) {
	    if (n != null && n.getId().equals(newsId)) {
		founded = true;
	    }
	}
	if (!founded) {
	    if (topFiveRecentWatchedList.size() == 5) {
		topFiveRecentWatchedList.remove();
	    }
	    topFiveRecentWatchedList.add(newsDao.findByIdOnSteroid(newsId));
	    session.setAttribute("topFiveRecentUpdateList", topFiveRecentWatchedList);
	}
	founded = false;
	//Nhúng home.jsp vô
	request.getRequestDispatcher("/views/news_detail.jsp").forward(request, response);
    }
}
