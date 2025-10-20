package com.fpoly.news.dao;

import com.fpoly.news.entity.User;

public interface UserDao extends CrudDao<User, String> {
    User findByFullname(String fullname);
    User authentication(String id, String password);
}
