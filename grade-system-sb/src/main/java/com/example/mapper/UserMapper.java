package com.example.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.entity.User;

@Mapper
public interface UserMapper {
	/**loginIdでユーザーを1件検索する。ログイン認証で使う
	 * 
	 * @param loginId
	 * @return
	 */
	public User selectByLoginId(String loginId) ;
	
	/**userIdでユーザーを1件検索する
	 * 
	 * @param userId
	 * @return
	 */
	public User selectById(int userId);
	
}
