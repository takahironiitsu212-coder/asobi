package com.example.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.entity.Classes;

@Mapper
public interface ClassMapper {
	/**クラスを全件取得する。ORDER BY grade_level, class_name で並び替える
	 * 
	 * @return
	 */
	public List<Classes> selectAll();
	
	/**classIdでクラスを1件取得する
	 * 
	 * @param classId
	 * @return
	 */
	public Classes selectById(int classId);
	
	
}
