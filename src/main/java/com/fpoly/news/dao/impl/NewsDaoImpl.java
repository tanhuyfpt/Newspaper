package com.fpoly.news.dao.impl;

import java.util.List;


import com.fpoly.news.dao.NewsDao;
import com.fpoly.news.entity.News;
import com.fpoly.news.util.XJdbc;
import com.fpoly.news.util.XQuery;

public class NewsDaoImpl implements NewsDao {

    private final String createSql = "insert into News values (?,?,?,?,?,?,?,?,?)";
    private final String updateSql = "update News set Title = ?, Content = ?, Image = ?, PostedDate = ?, AuthorId = ?, ViewCount = ?, CategoryId = ?, Home = ? where Id = ?";
    private final String deleteByIdSql = "delete from News where Id = ?";
    private final String findAllSql = "select * from News";
    private final String findByIdSql = "select * from News where Id = ?";
    private final String findTopFiveMostViewdSql = "select top 5 Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News order by ViewCount desc";
    private final String findTopFiveRecentUpdateSql = "select top 5 Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News order by PostedDate desc";
    private final String findAllByCategoryIdSql = "select Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News where categoryId = ? order by PostedDate desc";
    private final String findAllHeadlineSql = "select Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News where Home = 'true' order by PostedDate desc";
    private final String findByIdOnSteroidSql = "select Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News where Id = ?";
    private final String findTopFiveSimilarNewsSql = "select Top 5 Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News where categoryId = ? and Id != ? order by NEWID()";
    private final String findAllOnSteroidSql = "select Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News";
    private final String findByAuthorIdOnSteroidSql = "select Id, Title, Content, Image, PostedDate, dbo.GetAuthorName(AuthorId) as AuthorId, ViewCount, dbo.GetCategoryName(CategoryId) AS CategoryId, Home from News where authorId = ? order by NEWID()";

    @Override
    public News create(News entity) {
	XJdbc.executeUpdate(createSql, entity.getId(), entity.getTitle(), entity.getContent(), entity.getImage(),
		entity.getPostedDate(), entity.getAuthorId(), entity.getViewCount(), entity.getCategoryId(),
		entity.isHome());
	return entity;
    }

    @Override
    public void update(News entity) {
	XJdbc.executeUpdate(updateSql, entity.getTitle(), entity.getContent(), entity.getImage(),
		entity.getPostedDate(), entity.getAuthorId(), entity.getViewCount(), entity.getCategoryId(),
		entity.isHome(), entity.getId());

    }

    @Override
    public void deleteById(String id) {
	XJdbc.executeUpdate(deleteByIdSql, id);
    }

    @Override
    public List<News> findAll() {
	List<News> beanList = XQuery.getBeanList(News.class, findAllSql);
	return beanList;
    }

    @Override
    public News findById(String id) {
	News bean = XQuery.getSingleBean(News.class, findByIdSql, id);
	return bean;
    }

    @Override
    public List<News> findTopFiveMostViewd() {
	List<News> beanList = XQuery.getBeanList(News.class, findTopFiveMostViewdSql);
	return beanList;
    }

    @Override
    public List<News> findTopFiveRecentUpdate() {
	List<News> beanList = XQuery.getBeanList(News.class, findTopFiveRecentUpdateSql);
	return beanList;
    }

    @Override
    public List<News> findAllByCategoryId(String id) {
	List<News> beanList = XQuery.getBeanList(News.class, findAllByCategoryIdSql, id);
	return beanList;
    }

    @Override
    public List<News> findAllHeadline() {
	List<News> beanList = XQuery.getBeanList(News.class, findAllHeadlineSql);
	return beanList;
    }

    @Override
    public News findByIdOnSteroid(String id) {
	News bean = XQuery.getSingleBean(News.class, findByIdOnSteroidSql, id);
	return bean;
    }

    @Override
    public List<News> findTopFiveSimilarNews(String categoryId, String newsId) {
	List<News> beanList = XQuery.getBeanList(News.class, findTopFiveSimilarNewsSql, categoryId, newsId);
	return beanList;
    }

    @Override
    public List<News> findAllOnSteroid() {
	// TODO Auto-generated method stub
	List<News> beanList = XQuery.getBeanList(News.class, findAllOnSteroidSql);
	return beanList;
    }

    @Override
    public List<News> findByAuthorIdOnSteroid(String id) {
	// TODO Auto-generated method stub
	List<News> beanList = XQuery.getBeanList(News.class, findByAuthorIdOnSteroidSql, id);
	return beanList;
    }
    
    /*
    public static void main(String[] args) {
	List<News> list = new NewsDaoImpl().findByAuthorIdOnSteroid("U001");
	list.forEach(n -> {
	    System.out.println(n.getAuthorId());
	});
    }
    */
}
