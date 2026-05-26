package com.example.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.dto.StudentSearchDto;
import com.example.entity.Student;

@Mapper
public interface StudentMapper {
	/**
	 * 検索条件で絞り込んで一覧取得。条件がnullなら全件取得
	 * @param dto
	 * @return
	 */
	public List<Student> selectList(StudentSearchDto dto);
	
	/**
	 * 全件取得。成績登録のプルダウンで使う
	 * @return
	 */
	public List<Student> selectAll();
	
	/**
	 * studentIdで1件取得。編集フォームの初期表示で使う
	 * @param studentId
	 * @return
	 */
	public Student selectById(int studentId);
	
	/**
	 * 新規登録。自動採番されたIDをstudent.studentIdにセットして返す
	 * @param student
	 * @return
	 */
	public int insert(Student student);
	
	/**
	 * 更新。studentIdで対象を特定する
	 * @param student
	 * @return
	 */
	public int update(Student student);
	
	/**
	 * 削除。studentIdで対象を特定する
	 * @param studentId
	 * @return
	 */
	public int delete(int studentId);

}
