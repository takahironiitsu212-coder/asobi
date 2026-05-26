package com.example.dto;

import lombok.Data;

@Data
public class OutputConditionDto {
	//クラスID。nullの場合は全クラスを対象にする
	private Integer classId;
	//年度。必須
	private int year;
	//学期。必須（1 or 2）
	private int term;
}
