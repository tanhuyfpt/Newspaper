package com.fpoly.news.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import com.fpoly.news.dao.impl.CategoryDaoImpl;
import com.fpoly.news.dao.impl.NewsDaoImpl;
import com.fpoly.news.dao.impl.NewsletterDaoImpl;
import com.fpoly.news.entity.News;
import com.fpoly.news.entity.Newsletter;

/**
 * Servlet implementation class HomeServlet
 */
@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    //these attribute will still intact even if you when back from another servlet
    
    private String page;
    private String homeTitle = "BREAKING NEWS";

    private NewsDaoImpl newsDao = new NewsDaoImpl();
    private CategoryDaoImpl categoryDao = new CategoryDaoImpl();
    private NewsletterDaoImpl newsletterDao = new NewsletterDaoImpl();
    
    private List<News> topFiveMostViewList = new ArrayList<>();
    private List<News> topFiveRecentUpdateList = new ArrayList<>();
    private List<News> newsList = new ArrayList<>();
    private Queue<News> topFiveRecentWatchedList = new LinkedList<>();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public HomeServlet() {
	super();
	// TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {

	// Tìm top 5 tin có nhiều lược view nhất
	topFiveMostViewList = newsDao.findTopFiveMostViewd();
	request.setAttribute("topFiveMostViewList", topFiveMostViewList);
	
	
	
	// Tìm top 5 tin vừa được update
	topFiveRecentUpdateList = newsDao.findTopFiveRecentUpdate();
	request.setAttribute("topFiveRecentUpdateList", topFiveRecentUpdateList);
	
	
	
	/*
	 * 	Chuyển hướng nôi dung trong trang
	 * Mã giả:
	 * 1. Khi nới mở servlet này lên thì cái page param nó chưa được tạo nên giá trị của nó là null
	 * 2. Vì vậy ở lúc này sẻ đổ các tin nóng lên trang
	 * 3. Nếu cái page param là home thì có nghĩa nút link home đã được click
	 * 4. Nên nên vẫn đỗ các tin nóng lại lên trang
	 * 5. Nếu không thuộc 2 trường hợp trên thì đổ data dựa trên giá trị param của page
	 * */
	page = request.getParameter("page");
	if (page == null || page.equals("home")) {
	    homeTitle = "BREAKING NEWS";
	    newsList = newsDao.findAllHeadline();
	} else {
	    homeTitle = page.toUpperCase();
	    String categoryId = categoryDao.findByName(page).getId();
	    newsList = newsDao.findAllByCategoryId(categoryId);
	}
	request.setAttribute("homeTitle", homeTitle);
	request.setAttribute("newsList", newsList);
	
	
	
	/*
	 * 	Đổ dữ liệu lên danh sách những tin đã được xem
	 * Chú thích: Queue là cái hàng đợi giống như đi mua cafe ở Highland vậy,
	 * ai mua xong thì dọt, nguyên 1 đám ở sau tiến lên 1 bước
	 * Mã giả:
	 * 1. Lấy queue đang được nhốt ở trên session xuống
	 * 2. Nếu không có cái queue nào ở trên đó thì nhốt cái danh sách liên kết đơn rỗng vào nếu không nó sẽ lỗi & làm xập cái web
	 * 3. Nhốt nó ngược lại vào attribute để cho home.jsp bên dưới nó lấy
	 * */
	HttpSession session = request.getSession();
	topFiveRecentWatchedList = session.getAttribute("topFiveRecentUpdateList") == null 
		? new LinkedList<>() 
		: (Queue<News>) session.getAttribute("topFiveRecentUpdateList");
	request.setAttribute("topFiveRecentWatchedList", topFiveRecentWatchedList);
	
	//Nhúng home.jsp vô
	request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	
	String action = request.getParameter("action");
	String email = request.getParameter("email");
	if (action != null && action.equals("Submit")) {
	    Newsletter newsletter = new Newsletter(email, true);
	    newsletterDao.create(newsletter);
	    this.doGet(request, response);
	}
	
    }
}
