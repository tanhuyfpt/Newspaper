package com.fpoly.news.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fpoly.news.dao.impl.CategoryDaoImpl;
import com.fpoly.news.entity.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CategoryAdminServlet
 */
@WebServlet("/admin/category")
public class AdminCategoryServlet extends HttpServlet
	implements ControllerInterface<HttpServletRequest, HttpServletResponse> {
    private static final long serialVersionUID = 1L;
    
    String lastCategoryId = "";
    
    CategoryDaoImpl categoryDao = new CategoryDaoImpl();

    List<Category> categoryList = new ArrayList<>();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminCategoryServlet() {
	super();
	// TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    /**
     *
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	categoryList = categoryDao.findAll();
	lastCategoryId = categoryList.get(categoryList.size() - 1).getId();
	request.setAttribute("categoryList", categoryList);
	request.setAttribute("newCategoryId", this.autoGenerateId(lastCategoryId));
	request.getRequestDispatcher("/views/controller.jsp?page=category").forward(request, response);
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
	case "Check All":
	    this.checkAll(request, response);
	    break;
	case "Uncheck All":
	    this.uncheckAll(request, response);
	    break;
	case "Create":
	    this.create(request, response);
	    break;
	case "Update":
	    this.update(request, response);
	    break;
	case "Delete":
	    this.delete(request, response);
	    break;
	case "Search":
	    this.search(request, response);
	    break;
	default:
	    throw new IllegalArgumentException("Unexpected value: " + action);
	}
    }

    @Override
    public void checkAll(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub
	request.setAttribute("checkAll", true);
	doGet(request, response);
    }

    @Override
    public void uncheckAll(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub
	request.setAttribute("uncheckAll", false);
	doGet(request, response);
    }

    @Override
    public void create(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String id = request.getParameter("id");
	String name = request.getParameter("name");
	Category category = new Category(id, name);
	categoryDao.create(category);
	doGet(request, response);
    }

    @Override
    public void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String[] idList = request.getParameterValues("checkbox");
	for (String id : idList) {
	    String name = request.getParameter("name" + id);
	    Category category = new Category(id, name);
	    categoryDao.update(category);
	}
	doGet(request, response);
    }

    @Override
    public void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String[] idList = request.getParameterValues("checkbox");
	for (String id : idList) {
	    categoryDao.deleteById(id);
	}
	doGet(request, response);
    }

    @Override
    public void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String categoryIdOrName = request.getParameter("search");
	if (categoryIdOrName.toLowerCase().equals("all")) {
	    doGet(request, response);
	} else {
	    categoryList = new ArrayList<>();
	    Category category;
	    if (this.digitFouned(categoryIdOrName)) {
		category = categoryDao.findById(categoryIdOrName);
	    } else {
		category = categoryDao.findByName(categoryIdOrName);
	    }
	    categoryList.add(category);
	    request.setAttribute("categoryList", categoryList);
	    request.setAttribute("newCategoryId", this.autoGenerateId(lastCategoryId));
	    request.getRequestDispatcher("/views/controller.jsp").forward(request, response);
	}
    }
}
