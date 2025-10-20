package com.fpoly.news.dao.impl;

import java.util.List;

import com.fpoly.news.dao.NewsletterDao;
import com.fpoly.news.entity.Newsletter;
import com.fpoly.news.util.XJdbc;
import com.fpoly.news.util.XQuery;

public class NewsletterDaoImpl implements NewsletterDao {

	private final String createSql = "insert into Newsletters values (?,?)";
	private final String updateSql = "update Newsletters set Enabled = ? where Email = ?";
	private final String deleteByIdSql = "delete from Newsletters where Email = ?";
	private final String findAllSql = "select * from Newsletters";
	private final String findByIdSql = "select * from Newsletters where Email = ?";
	
	@Override
	public Newsletter create(Newsletter entity) {
		XJdbc.executeUpdate(createSql, entity.getEmail(), entity.isEnabled());
		return entity;
	}

	@Override
	public void update(Newsletter entity) {
		XJdbc.executeUpdate(updateSql, entity.isEnabled(), entity.getEmail());
		
	}

	@Override
	public void deleteById(String id) {
		XJdbc.executeUpdate(deleteByIdSql, id);
		
	}

	@Override
	public List<Newsletter> findAll() {
		List<Newsletter> beanList = XQuery.getBeanList(Newsletter.class, findAllSql);
		return beanList;
	}

	@Override
	public Newsletter findById(String id) {
		Newsletter bean = XQuery.getSingleBean(Newsletter.class, findByIdSql, id);
		return bean;
	}

}
