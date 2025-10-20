package com.fpoly.news.dao.impl;

import java.util.List;

import com.fpoly.news.dao.UserDao;
import com.fpoly.news.entity.User;
import com.fpoly.news.util.XJdbc;
import com.fpoly.news.util.XQuery;

public class UserDaoImpl implements UserDao {

    private final String createSql = "insert into Users values (?,?,?,?,?,?,?,?)";
    private final String updateSql = "update Users set Password = ?, Fullname = ?, Birthday = ?, Gender = ?, Mobile = ?, Email = ?, Role = ? where Id = ?";
    private final String deleteByIdSql = "delete from Users where Id = ?";
    private final String findAllSql = "select * from Users";
    private final String findByIdSql = "select * from Users where Id = ?";
    private final String findByFullname = "select * from Users where fullname = ?";
    private final String authentication = "select * from Users where id = ? and password = ?";
    
    @Override
    public User create(User entity) {
	XJdbc.executeUpdate(createSql, entity.getId(), entity.getPassword(), entity.getFullname(), entity.getBirthday(),
		entity.isGender(), entity.getMobile(), entity.getEmail(), entity.isRole());
	return entity;
    }

    @Override
    public void update(User entity) {
	XJdbc.executeUpdate(updateSql, entity.getPassword(), entity.getFullname(), entity.getBirthday(),
		entity.isGender(), entity.getMobile(), entity.getEmail(), entity.isRole(), entity.getId());

    }

    @Override
    public void deleteById(String id) {
	XJdbc.executeUpdate(deleteByIdSql, id);
    }

    @Override
    public List<User> findAll() {
	List<User> beanList = XQuery.getBeanList(User.class, findAllSql);
	return beanList;
    }

    @Override
    public User findById(String id) {
	User bean = XQuery.getSingleBean(User.class, findByIdSql, id);
	return bean;
    }

    @Override
    public User findByFullname(String fullname) {
	User bean = XQuery.getSingleBean(User.class, findByFullname, fullname);
	return bean;
    }

    @Override
    public User authentication(String id, String password) {
	// TODO Auto-generated method stub
	User bean = XQuery.getSingleBean(User.class, authentication, id, password);
	return bean;
    }
    /*
    public static void main(String[] args) {
	UserDaoImpl userDao = new UserDaoImpl();
	System.out.println(userDao.authentication("U001", "password123"));
    }
     */
}
