package com.example.dto;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class GradeDto {
	private int gradeId;
	private int studentId;
	private String studentNo;
	private String studentName;
	private int subjectId;
	private String subjectName;
	private double score;
	private String grade;
	private int year;
	private int term;
	private Timestamp createdAt;

}
