package com.example.dto;

import lombok.Data;

@Data
public class GradeSearchDto {
	//学生ID。nullの場合は検索条件に含めない
	private Integer studentId;
	//科目ID。nullの場合は検索条件に含めない
	private Integer subjectId;
	//年度。nullの場合は検索条件に含めない
	private Integer year;
	//学期。nullの場合は検索条件に含めない
	private Integer term;
}
