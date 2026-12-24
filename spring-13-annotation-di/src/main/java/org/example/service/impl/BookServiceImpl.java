package org.example.service.impl;

import org.example.dao.BookDao;
import org.example.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {
  // @Autowired: 注入引用类型, 自动装配模式, 默认按类型装配
  // 存在多个同类型 bean 时, 可配合 @Qualifier("bookDao") 按名称装配 (名称对应 @Repository("bookDao"))
  private BookDao bookDao;

  @Autowired
  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }

  @Override
  public void save() {
    bookDao.save();
    System.out.println("book service save ...");
  }
}
