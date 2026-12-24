package org.example.service.impl;

import org.example.dao.BookDao;
import org.example.service.BookService;

public class BookServiceImpl implements BookService {
  // 属性类型 BookDao, 属性名 bookDao
  private BookDao bookDao;

  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }

  @Override
  public void save() {
    bookDao.save();
    System.out.println("book service save ...");
  }
}
