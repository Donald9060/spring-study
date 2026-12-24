package org.example.service.impl;

import org.example.dao.BookDao;
import org.example.service.BookService;

public class BookServiceImpl implements BookService {
  private BookDao bookDao;

  @Override
  public void save() {
    System.out.println("book service save ...");
    bookDao.save();
  }

  // 通过 setter 方法注入, 由 IoC 容器调用
  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }
}
