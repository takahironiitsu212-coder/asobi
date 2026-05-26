package com.example.dto;

import lombok.Data;

@Data
public class SubjectSearchDto {
	//科目コード。nullまたは空文字の場合は検索条件に含めない
	private String subjectCode;
	
	//科目名。nullまたは空文字の場合は検索条件に含めない
	private String subjectName;

}
