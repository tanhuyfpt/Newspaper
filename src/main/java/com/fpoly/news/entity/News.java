package com.fpoly.news.entity;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class News {
	private String id;
	private String title;
	private String content;
	private String image;
	private Date postedDate;
	private String authorId;
	private int viewCount;
	private String categoryId;
	private boolean home; //be on first page or not
}
