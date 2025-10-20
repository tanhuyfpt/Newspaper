package com.fpoly.news.dao;

import java.util.List;

public interface CrudDao<Entity, Id> {
	Entity create(Entity entity);
	void update(Entity entity);
	void deleteById(Id id);
	List<Entity> findAll();
	Entity findById(Id id);
}
