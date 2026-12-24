package org.example.config;

import com.alibaba.druid.pool.DruidDataSource;
import org.example.dao.BookDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class JdbcConfig {
  @Value("com.mysql.cj.jdbc.Driver")
  private String driver;
  @Value("jdbc:mysql://127.0.0.1:3306/db?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=UTF-8&zeroDateTimeBehavior=convertToNull&useSSL=false&allowPublicKeyRetrieval=true")
  private String url;
  @Value("root")
  private String userName;
  @Value("root")
  private String password;

  // 引用类型依赖注入只需要为 bean 方法设置形参即可, 容器会根据类型自动装配对象
  @Bean
  public DataSource dataSource(BookDao bookDao) {
    // Bean 创建方法中不应有业务逻辑调用 (演示用)
    bookDao.save();

    DruidDataSource ds = new DruidDataSource();
    ds.setDriverClassName(driver);
    ds.setUrl(url);
    ds.setUsername(userName);
    ds.setPassword(password);
    return ds;
  }
}
