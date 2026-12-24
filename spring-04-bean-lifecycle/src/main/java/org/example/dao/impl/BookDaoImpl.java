package org.example.dao.impl;

import org.example.dao.BookDao;

public class BookDaoImpl implements BookDao {
  @Override
  public void save() {
    System.out.println("book dao save ...");
  }

  // bean 初始化方法
  public void init() {
    System.out.println("book dao init ...");
  }

  // bean 销毁方法
  public void destroy() {
    System.out.println("book dao destroy ...");
  }
}
