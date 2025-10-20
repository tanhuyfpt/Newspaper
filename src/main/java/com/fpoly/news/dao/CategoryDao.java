package com.fpoly.news.dao;

import com.fpoly.news.entity.Category;

public interface CategoryDao extends CrudDao<Category, String> {
	Category findByName(String categoryName);
}
