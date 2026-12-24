package org.example.dao.impl;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.example.dao.BookDao;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

@Repository
// @Scope 设置 bean 的作用域
@Scope("singleton")
public class BookDaoImpl implements BookDao {
  @Override
  public void save() {
    System.out.println("book dao save ...");
  }

  // @PostConstruct 用于指定初始化方法
  @PostConstruct
  public void init() {
    System.out.println("book dao init ...");
  }

  // @PreDestroy 用于指定销毁方法
  @PreDestroy
  public void destroy() {
    System.out.println("book dao destroy ...");
  }
}
