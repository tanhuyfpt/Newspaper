package com.fpoly.news.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fpoly.news.dao.impl.CategoryDaoImpl;
import com.fpoly.news.dao.impl.NewsDaoImpl;
import com.fpoly.news.dao.impl.NewsletterDaoImpl;
import com.fpoly.news.dao.impl.UserDaoImpl;
import com.fpoly.news.entity.User;
import com.fpoly.news.util.XDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/admin/user")
public class AdminUserServlet extends HttpServlet
	implements ControllerInterface<HttpServletRequest, HttpServletResponse> {
    private static final long serialVersionUID = 1L;

    String lastUserId = "";
    
    UserDaoImpl userDao = new UserDaoImpl();
    
    List<User> userList = new ArrayList<>();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminUserServlet() {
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
	userList = userDao.findAll();
	request.setAttribute("userList", userList);

	lastUserId = userList.get(userList.size() - 1).getId();
	request.setAttribute("newUserId", this.autoGenerateId(lastUserId));

	request.getRequestDispatcher("/views/controller.jsp?page=user").forward(request, response);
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
	case "Update":
	    this.update(request, response);
	    break;
	case "Delete":
	    this.delete(request, response);
	    break;
	case "Create":
	    this.create(request, response);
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
	request.setAttribute("checkAll", true);
	doGet(request, response);
    }

    @Override
    public void uncheckAll(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	request.setAttribute("checkAll", false);
	doGet(request, response);
    }

    @Override
    public void create(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String id = request.getParameter("id");
	String password = request.getParameter("password");
	String fullname = request.getParameter("fullname");
	Date birthday = XDate.parse(request.getParameter("birthday"));
	boolean gender = request.getParameter("gender").equals("male") ? true : false;
	String mobile = request.getParameter("mobile");
	String email = request.getParameter("email");
	boolean role = request.getParameter("role").equals("admin") ? true : false;

	User user = new User(id, password, fullname, birthday, gender, mobile, email, role);
	userDao.create(user);

	doGet(request, response);
    }

    @Override
    public void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String[] idList = request.getParameterValues("checkbox");
	if (idList != null) {
	    for (String id : idList) {
		String password = request.getParameter("password" + id);
		String fullname = request.getParameter("fullname" + id);
		Date birthday = XDate.parse(request.getParameter("birthday" + id));
		boolean gender = request.getParameter("gender" + id).equals("male") ? true : false;
		String mobile = request.getParameter("mobile" + id);
		String email = request.getParameter("email" + id);
		boolean role = request.getParameter("role" + id).equals("admin") ? true : false;
		User user = new User(id, password, fullname, birthday, gender, mobile, email, role);
		userDao.update(user);
	    }
	}
	doGet(request, response);
    }

    @Override
    public void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String[] idList = request.getParameterValues("checkbox");
	if (idList != null) {
	    for (String id : idList) {
		userDao.deleteById(id);
	    }
	}
	doGet(request, response);
    }

    @Override
    public void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	String userIdOrName = request.getParameter("search");
	if (userIdOrName.equals("all")) {
	    doGet(request, response);
	} else {
	    userList = new ArrayList<>();
	    User user;
	    if (this.digitFouned(userIdOrName)) {
		user = userDao.findById(userIdOrName);

	    } else {
		user = userDao.findByFullname(userIdOrName);
	    }
	    userList.add(user);
	    request.setAttribute("userList", userList);
	    request.setAttribute("newUserId", this.autoGenerateId(lastUserId));
	    request.getRequestDispatcher("/views/controller.jsp").forward(request, response);
	}
    }

}
