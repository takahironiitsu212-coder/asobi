package com.example.entity;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class Grade {
	private int gradeId;
	
	private int studentId;
	
	private int subjectId;
	
	private int userId;
	
	private double score;
	
	private String grade;
	
	private int year;
	
	private int term;
	
	private Timestamp createdAt;
	
	private Timestamp updatedAt;

}
