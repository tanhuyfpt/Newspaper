package com.fpoly.news.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fpoly.news.dao.impl.NewsletterDaoImpl;
import com.fpoly.news.entity.Newsletter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class NewsletterAdminServlet
 */
@WebServlet("/admin/newsletter")
public class AdminNewsletterServlet extends HttpServlet
	implements ControllerInterface<HttpServletRequest, HttpServletResponse> {
    private static final long serialVersionUID = 1L;

    NewsletterDaoImpl newsletterDao = new NewsletterDaoImpl();

    List<Newsletter> newsletterList = new ArrayList<>();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminNewsletterServlet() {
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

	newsletterList = newsletterDao.findAll();
	request.setAttribute("newsletterList", newsletterList);
	request.getRequestDispatcher("/views/controller.jsp?page=newsletter").forward(request, response);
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
	    checkAll(request, response);
	    break;
	case "Uncheck All":
	    uncheckAll(request, response);
	    break;
	case "Create":
	    create(request, response);
	    break;
	case "Update":
	    update(request, response);
	    break;
	case "Delete":
	    delete(request, response);
	    break;
	case "Search":
	    search(request, response);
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
	request.setAttribute("checkAll", false);
	doGet(request, response);
    }

    @Override
    public void create(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String email = request.getParameter("email");
	boolean enabled = request.getParameter("enabled").equals("enabled") ? true : false;
	Newsletter newsletter = new Newsletter(email, enabled);
	newsletterDao.create(newsletter);
	doGet(request, response);
    }

    @Override
    public void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String[] emailList = request.getParameterValues("checkbox");
	for (String email : emailList) {
	    boolean enabled = request.getParameter("enabled" + email).equals("enabled") ? true : false;
	    Newsletter newsletter = new Newsletter(email, enabled);
	    newsletterDao.update(newsletter);
	}
	doGet(request, response);
    }

    @Override
    public void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String[] emailList = request.getParameterValues("checkbox");
	for (String email : emailList) {
	    newsletterDao.deleteById(email);
	}
	doGet(request, response);
    }

    @Override
    public void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String email = request.getParameter("search");
	if (email.toLowerCase().trim().equals("all")) {
	    doGet(request, response);
	} else {
	    newsletterList = new ArrayList<>();
	    Newsletter newsletter = newsletterDao.findById(email);
	    newsletterList.add(newsletter);
	    request.setAttribute("newsletterList", newsletterList);
	    request.getRequestDispatcher("/views/controller.jsp").forward(request, response);
	}
    }

}
