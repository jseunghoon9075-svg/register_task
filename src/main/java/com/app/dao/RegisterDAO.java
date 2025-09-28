package com.app.dao;


import org.apache.ibatis.session.SqlSession;

import com.app.myBatis.config.MyBatisConfig;
import com.app.vo.RegisterVO;

public class RegisterDAO {
   
   public SqlSession sqlSession;
   
   public RegisterDAO() {
      sqlSession = MyBatisConfig.getSqlSessionFactory().openSession(true);
   }
   
   public void join(RegisterVO registerVO) {
	   sqlSession.insert("register.insert", registerVO);
   }
}