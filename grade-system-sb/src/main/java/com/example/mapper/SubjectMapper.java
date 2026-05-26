package com.example.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.dto.SubjectSearchDto;
import com.example.entity.Subject;

@Mapper
public interface SubjectMapper {
	/**
	 * 検索条件で絞り込んで一覧取得
	 * @param dto
	 * @return
	 */
	public List<Subject> selectList(SubjectSearchDto dto);
	/**
	 * 全件取得。成績登録のプルダウンで使う
	 * @return
	 */
	public List<Subject> selectAll();
	/**
	 * subjectIdで1権取得
	 * @param subjectId
	 * @return
	 */
	public Subject selectById(int subjectId);
	/**
	 * 新規登録
	 * @param subject
	 * @return
	 */
	public int insert(Subject subject);
	/**
	 * 更新
	 * @param subject
	 * @return
	 */
	public int update(Subject subject);
	/**
	 * 削除
	 * @param subjectId
	 * @return
	 */
	public int delete(int subjectId);
}
