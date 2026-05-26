package com.example.dto;

import lombok.Data;

@Data
public class StudentSearchDto {
	//学籍番号。nullまたは空文字の場合は検索条件に含めない
	private String studentNo;
	
	//氏名。nullまたは空文字の場合は検索条件に含めない
	private String name;
	
	//クラスID。nullの場合は検索条件に含めない。intではなくIntegerにする(nullを持てるようにするため)
	private Integer classId;
}
