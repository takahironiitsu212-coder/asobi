package com.example.entity;

import java.sql.Timestamp;

import lombok.Data;


@Data
public class User {
	
	private int userId;
	
	private String loginId;
	
	private String password;
	
	private String name;
	
	private String role;

	private Timestamp createdAt;
	
	private Timestamp updatedAt;
	
}
