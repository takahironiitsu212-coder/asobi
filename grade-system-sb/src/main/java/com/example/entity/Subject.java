package com.example.entity;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class Subject {
	private String subjectId;
	
	private String subjectCode;
	
	private String subjectName;
	
	private int credit;
	
	private String teacherName;
	
	private Timestamp createdAt;
	
	private Timestamp updatedAt;	
}
