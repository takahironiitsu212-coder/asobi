package com.example.entity;

import java.sql.Date;
import java.sql.Timestamp;

import lombok.Data;

@Data
public class Student {
	private int studentId;
	
	private String studentNo;
	
	private String name;
	
	private String nameKana;
	
	private int classId;
	
	private Date birthDate;
	
	private Timestamp createdAt;
	
	private Timestamp updatedAt;
}
