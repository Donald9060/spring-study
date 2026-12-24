package org.example.dao.impl;

import org.example.dao.BookDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository("bookDao")
public class BookDaoImpl implements BookDao {
  // @Value: 注入简单类型 (无需提供 set 方法)
  @Value("${name}")
  private String name;

  @Override
  public void save() {
    System.out.println("book dao save ... " + name);
  }
}
