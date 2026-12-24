package org.example.config;

import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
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

  // 定义 bean 返回 MapperScannerConfigurer 对象, 用于扫描 Mapper 接口
  @Bean
  public static MapperScannerConfigurer mapperScannerConfigurer() {
    MapperScannerConfigurer msc = new MapperScannerConfigurer();
    msc.setBasePackage("org.example.dao");
    return msc;
  }
}
