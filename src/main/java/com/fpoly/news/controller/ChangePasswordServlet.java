package com.fpoly.news.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.fpoly.news.dao.impl.NewsDaoImpl;
import com.fpoly.news.dao.impl.UserDaoImpl;
import com.fpoly.news.entity.User;
import com.fpoly.news.util.XAuth;

/**
 * Servlet implementation class ChangePasswordServlet
 */
@WebServlet("/cpassword")
public class ChangePasswordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	String message = "Enter the old one once then the new ones twice";
	
	UserDaoImpl userDao = new UserDaoImpl();
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChangePasswordServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	    request.setAttribute("message", message);
	    request.getRequestDispatcher("/views/change_password.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id = request.getParameter("id");
		String currentPassword = request.getParameter("currentPassword");
		String newsPassword = request.getParameter("newPassword");
		String comfirmPassword = request.getParameter("comfirmPassword");
		
		User user = userDao.findById(id);
		if (user == null) {
		    message = "wrong id";
		} else if (newsPassword == null || comfirmPassword == null || !newsPassword.equals(comfirmPassword)) {
		    message = "check new password or comfirm password";
		} else if (!user.getPassword().equals(currentPassword)) {
		    message = "wrong current password";
		} else {
		    user.setPassword(newsPassword);
		    userDao.update(user);
		    message = "change password successfully - log in again";
		}
		doGet(request, response);
	}

}
