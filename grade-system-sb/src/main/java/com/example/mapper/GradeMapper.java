package com.example.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.dto.GradeDto;
import com.example.dto.GradeSearchDto;

@Mapper
public interface GradeMapper {
	/**
	 * 3テーブルJOINで成績一覧を取得。GradeDtoに格納する
	 * @param dto
	 * @return
	 */
	public List<GradeDto> selectList(GradeSearchDto dto);
	
	
	
}
