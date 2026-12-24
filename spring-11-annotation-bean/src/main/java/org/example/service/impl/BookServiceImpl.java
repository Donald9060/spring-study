package org.example.service.impl;

import org.example.dao.BookDao;
import org.example.service.BookService;
import org.springframework.stereotype.Service;

// @Component 定义 bean
// @Service: @Component 衍生注解, 用于业务层 bean 定义
@Service
public class BookServiceImpl implements BookService {
  // 本模块仅演示注解定义 bean, 依赖注入详见 spring-13
  private BookDao bookDao;

  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }

  @Override
  public void save() {
    if (bookDao != null) {
      bookDao.save();
    }
    System.out.println("book service save ...");
  }
}
