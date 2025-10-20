package com.fpoly.news.controller;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.converters.DateConverter;
import org.apache.commons.beanutils.converters.DateTimeConverter;

import com.fpoly.news.dao.impl.CategoryDaoImpl;
import com.fpoly.news.dao.impl.NewsDaoImpl;
import com.fpoly.news.entity.Category;
import com.fpoly.news.entity.News;
import com.fpoly.news.util.XDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

/**
 * Servlet implementation class AdminLockInServlet
 */
@MultipartConfig()
@WebServlet({ "/admin/lockin", "/admin/create", "/admin/update", "/admin/delete", "/admin/clear" })
public class AdminLockInServlet extends HttpServlet
	implements ControllerInterface<HttpServletRequest, HttpServletResponse> {
    private static final long serialVersionUID = 1L;

    News news = new News();
    String categoryName;
    String folder;

    NewsDaoImpl newsDao = new NewsDaoImpl();
    CategoryDaoImpl categoryDao = new CategoryDaoImpl();

    List<Category> categoryList = new ArrayList<>();
    List<News> newsList = new ArrayList<>();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminLockInServlet() {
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

	categoryList = categoryDao.findAll();

	newsList = newsDao.findAll();
	String newsId = newsList.get(newsList.size() - 1).getId();

	request.setAttribute("categoryList", categoryList);
	request.setAttribute("now", XDate.now());
	request.setAttribute("lastNewsId", this.autoGenerateId(newsId));
	request.getRequestDispatcher("/views/controller.jsp?page=lockin").forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	// TODO Auto-generated method stub

	String servletPath = request.getServletPath();
	System.out.println(servletPath);
	
	System.out.println(servletPath);
	if (servletPath == null) {
	    doGet(request, response);
	}

	DateTimeConverter dtc = new DateConverter(new Date());
	dtc.setPattern("yyyy-MM-dd");
	ConvertUtils.register(dtc, Date.class);

	try {
	    BeanUtils.populate(news, request.getParameterMap());
	    System.out.println(news);
	} catch (IllegalAccessException | InvocationTargetException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	}
	news.setImage(request.getParameter("imageName"));
	
	
	Part part = request.getPart("image");
	if (part != null) {
	    categoryName = categoryDao.findById(news.getCategoryId()).getName();
	    folder = "images" + "/" + categoryName.toLowerCase();
	    writeFile(request, part, folder);
	}

	switch (servletPath) {
	case "/admin/create":
	    create(request, response);
	    response.sendRedirect(request.getContextPath() + "/admin/news?page=news");
	    break;
	case "/admin/update":
	    update(request, response);
	    response.sendRedirect(request.getContextPath() + "/admin/news?page=news");
	    break;
	case "/admin/delete":
	    newsDao.deleteById(news.getId());
	    deleteImage(request, folder, request.getParameter("imageName"));
	    response.sendRedirect(request.getContextPath() + "/admin/news?page=news");
	    break;
	case "/admin/clear":
	    doGet(request, response);
	    break;
	default:
	    throw new IllegalArgumentException("Unexpected value: " + servletPath);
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
	newsDao.create(news);

    }

    @Override
    public void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	newsDao.update(news);
    }

    @Override
    public void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub
	newsDao.deleteById(news.getId());
	deleteImage(request, folder, request.getParameter("imageName"));
    }

    @Override
    public void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// TODO Auto-generated method stub

    }
    
    private void writeFile(HttpServletRequest request, Part part, String folder) {
	String path = request.getServletContext().getRealPath(folder);
	System.out.println(path);
	File dir = new File(path);
	if (!dir.exists())
	    dir.mkdir();
	try {
	    part.write(path + "/" + part.getSubmittedFileName());
	} catch (IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	}
    }

    private void deleteImage(HttpServletRequest request, String folder, String fileName) {
	// Get the absolute path of the folder inside your web app
	String path = request.getServletContext().getRealPath(folder);
	System.out.println(path);
	// Create a File object that points to the image
	File file = new File(path, fileName);

	// Check if it exists before deleting
	if (file.exists()) {
	    boolean deleted = file.delete(); // attempt to delete
	    if (deleted) {
		System.out.println("Image deleted successfully: " + fileName);
	    } else {
		System.out.println("Failed to delete image: " + fileName);
	    }
	} else {
	    System.out.println("Image not found: " + fileName);
	}
    }
}
