package com.fpoly.news.dao.impl;

import java.util.List;

import com.fpoly.news.dao.CategoryDao;
import com.fpoly.news.entity.Category;
import com.fpoly.news.util.XJdbc;
import com.fpoly.news.util.XQuery;

public class CategoryDaoImpl implements CategoryDao {
	
	private final String createSql = "insert into Categories values (?,?)";
	private final String updateSql = "update Categories set name = ? where id = ?";
	private final String deleteByIdSql = "delete from Categories where id = ?";
	private final String findAllSql = "select * from Categories";
	private final String findByIdSql = "select * from Categories where id = ?";
	private final String findByNameSql = "select * from Categories where name = ?";
	
	@Override
	public Category create(Category entity) {
		XJdbc.executeUpdate(createSql, entity.getId(), entity.getName());
		return entity;
	}

	@Override
	public void update(Category entity) {
		XJdbc.executeUpdate(updateSql, entity.getName(), entity.getId());
		
	}

	@Override
	public void deleteById(String id) {
		XJdbc.executeUpdate(deleteByIdSql, id);
		
	}

	@Override
	public List<Category> findAll() {
		List<Category> beanList = XQuery.getBeanList(Category.class, findAllSql); 
		return beanList;
	}

	@Override
	public Category findById(String id) {
		Category bean = XQuery.getSingleBean(Category.class, findByIdSql, id);
		return bean;
	}

	@Override
	public Category findByName(String categoryName) {
		Category bean = XQuery.getSingleBean(Category.class, findByNameSql, categoryName);
		return bean;
	}

}
