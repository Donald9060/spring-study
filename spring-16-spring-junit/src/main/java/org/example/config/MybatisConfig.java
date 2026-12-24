package org.example.config;

import org.mybatis.spring.SqlSessionFactoryBean;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

public class MybatisConfig {
  // SqlSessionFactoryBean 用于产生 SqlSessionFactory 对象
  @Bean
  public SqlSessionFactoryBean sqlSessionFactory(DataSource dataSource) {
    SqlSessionFactoryBean ssfb = new SqlSessionFactoryBean();
    ssfb.setTypeAliasesPackage("org.example.domain");
    ssfb.setDataSource(dataSource);
    return ssfb;
  }
}
