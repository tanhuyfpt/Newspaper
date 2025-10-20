package com.fpoly.news.dao;

import java.util.List;

import com.fpoly.news.entity.News;

public interface NewsDao extends CrudDao<News, String> {
	List<News> findTopFiveMostViewd();
	List<News> findTopFiveRecentUpdate();
	List<News> findAllByCategoryId(String id); 
	List<News> findAllHeadline();
	News findByIdOnSteroid(String id);
	List<News> findTopFiveSimilarNews(String categoryId, String newId);
	List<News> findAllOnSteroid();
	List<News> findByAuthorIdOnSteroid(String id);
}
