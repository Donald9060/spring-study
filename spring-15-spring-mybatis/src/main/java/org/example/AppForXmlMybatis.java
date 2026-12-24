package org.example;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.example.dao.AccountDao;

import java.io.IOException;
import java.io.InputStream;

public class AppForXmlMybatis {
  private static final String CONFIG_FILE = "sql-config.xml";

  public static void main(String[] args) {
    try (InputStream inputStream = Resources.getResourceAsStream(CONFIG_FILE)) {
      // 创建 SqlSessionFactory
      SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

      // 使用 try-with-resources 自动关闭 SqlSession
      try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
        AccountDao accountDao = sqlSession.getMapper(AccountDao.class);
        System.out.println("查询结果: " + accountDao.selectAll());
      }
    } catch (IOException e) {
      System.err.println("加载 MyBatis 配置文件失败: " + e.getMessage());
      e.printStackTrace();
    }
  }
}
