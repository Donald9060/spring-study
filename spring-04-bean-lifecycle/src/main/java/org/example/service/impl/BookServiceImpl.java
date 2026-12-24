package org.example.service.impl;

import org.example.dao.BookDao;
import org.example.service.BookService;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class BookServiceImpl implements BookService, InitializingBean, DisposableBean {
  private BookDao bookDao;

  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }

  @Override
  public void save() {
    System.out.println("book service save ...");
  }

  // afterPropertiesSet 方法会在所有属性设置完毕后调用
  @Override
  public void afterPropertiesSet() {
    System.out.println("book service init ...");
  }

  // destroy 方法会在容器关闭时调用
  @Override
  public void destroy() {
    System.out.println("book service destroy ...");
  }
}
