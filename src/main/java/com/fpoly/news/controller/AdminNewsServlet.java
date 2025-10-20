package com.fpoly.news.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fpoly.news.dao.impl.CategoryDaoImpl;
import com.fpoly.news.dao.impl.NewsDaoImpl;
import com.fpoly.news.entity.Category;
import com.fpoly.news.entity.News;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class NewsAdminServlet
 */
@WebServlet({ "/admin/news", "/lockin", "/filter", "/search" })
public class AdminNewsServlet extends HttpServlet
	implements ControllerInterface<HttpServletRequest, HttpServletResponse> {
    private static final long serialVersionUID = 1L;

    NewsDaoImpl newsDao = new NewsDaoImpl();
    CategoryDaoImpl categoryDao = new CategoryDaoImpl();

    List<Category> categoryList = new ArrayList<>();
    List<News> newsList = new ArrayList<>();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminNewsServlet() {
	super();
	// TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub
	newsList = newsDao.findAllOnSteroid();
	categoryList = categoryDao.findAll();
	request.setAttribute("newsList", newsList);
	request.setAttribute("categoryList", categoryList);
	request.setAttribute("categorySelection", "all");
	request.getRequestDispatcher("/views/controller.jsp?page=news").forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub
	String action = request.getParameter("action");
	switch (action) {
	case "Filter":
	    String categoryId = request.getParameter("category");
	    if (categoryId.equals("all")) {
		doGet(request, response);
	    } else {
		newsList = newsDao.findAllByCategoryId(categoryId);
		categoryList = categoryDao.findAll();
		request.setAttribute("categoryList", categoryList);
		request.setAttribute("categorySelection", categoryId);
		request.setAttribute("newsList", newsList);
		request.getRequestDispatcher("/views/controller.jsp").forward(request, response);
	    }
	    break;
	case "Search":
	    search(request, response);
	    break;
	case "Lock In":
	    String newsId = request.getParameter("radio");
	    News lockinNews = newsDao.findById(newsId);
	    request.setAttribute("lockinNews", lockinNews);
	    request.setAttribute("categoryList", categoryDao.findAll());
	    request.getRequestDispatcher("/views/controller.jsp").forward(request, response);
	    break;
	default:
	    throw new IllegalArgumentException("Unexpected value: " + action);
	}
    }

    @Override
    public void checkAll(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub

    }

    @Override
    public void uncheckAll(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub

    }

    @Override
    public void create(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub

    }

    @Override
    public void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub

    }

    @Override
    public void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub

    }

    @Override
    public void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String authorOrNewsId = request.getParameter("search");
	if (this.digitFouned(authorOrNewsId)) {
	    if (authorOrNewsId.substring(0, 1).equals("N")) {
		News news = newsDao.findById(authorOrNewsId);
		newsList.clear();
		newsList.add(news);
		categoryList = categoryDao.findAll();
	    } else {
		System.out.println(authorOrNewsId);
		newsList = newsDao.findByAuthorIdOnSteroid(authorOrNewsId);
		categoryList = categoryDao.findAll();

	    }
	    request.setAttribute("categoryList", categoryList);
	    request.setAttribute("categorySelection", "all");
	    request.setAttribute("newsList", newsList);
	    request.getRequestDispatcher("/views/controller.jsp").forward(request, response);
	} else {
	    if (authorOrNewsId.trim().toLowerCase().equals("all")) {
		doGet(request, response);
	    }
	}
    }

}
