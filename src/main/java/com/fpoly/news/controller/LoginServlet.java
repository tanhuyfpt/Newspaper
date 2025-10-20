package com.fpoly.news.controller;

import java.io.IOException;

import com.fpoly.news.dao.impl.UserDaoImpl;
import com.fpoly.news.entity.User;
import com.fpoly.news.util.XAuth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	String message = "Enter id and password";
	
	UserDaoImpl userDao = new UserDaoImpl();
	
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	    	request.setAttribute("message", message);
		request.getRequestDispatcher("/views/login.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	    
	    
	    String id = request.getParameter("id");
	    String password = request.getParameter("password");
	    
	    
	    if (id == null || password == null) {
		doGet(request, response);
	    } 
	    
	    User user = userDao.authentication(id, password);
	    if (user == null) {
		message = "Wrong id or password";
		doGet(request, response);
	    } else {
		XAuth.user = user;
		response.sendRedirect(request.getContextPath() + "/admin/lockin?page=lockin");
	    }
	}

}
