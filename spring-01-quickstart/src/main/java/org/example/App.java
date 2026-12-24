package org.example;

import org.example.dao.BookDao;
import org.example.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
    // 获取 IoC 容器
    ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

    // 通过 IoC 容器获取 bean 实例
    BookDao bookDao = (BookDao) ctx.getBean("bookDao");
    bookDao.save();

    BookService bookService = (BookService) ctx.getBean("bookService");
    bookService.save();
  }
}
