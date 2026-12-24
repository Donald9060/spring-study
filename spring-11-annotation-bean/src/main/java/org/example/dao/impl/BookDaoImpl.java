package org.example.dao.impl;

import org.example.dao.BookDao;
import org.springframework.stereotype.Repository;

// @Component 定义 bean
// @Repository: @Component 衍生注解, 用于数据层 bean 定义
@Repository("bookDao")
public class BookDaoImpl implements BookDao {
  @Override
  public void save() {
    System.out.println("book dao save ...");
  }
}
