package org.example;

import org.example.dao.BookDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppForScope {
  public static void main(String[] args) {
    ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
    BookDao bookDao1 = (BookDao) ctx.getBean("dao1");
    BookDao bookDao2 = (BookDao) ctx.getBean("dao2");

    bookDao1.save();
    bookDao2.save();

    // 非单例模式下, 两个对象的内存地址不同
    System.out.println(bookDao1);
    System.out.println(bookDao2);
  }
}
