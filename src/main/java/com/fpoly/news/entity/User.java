package com.fpoly.news.entity;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
	private String id;
	private String password;
	private String fullname;
	private Date birthday;
	private boolean gender;
	private String mobile;
	private String email;
	private boolean role;
}
