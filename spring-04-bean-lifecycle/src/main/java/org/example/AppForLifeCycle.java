package org.example;

import org.example.dao.BookDao;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppForLifeCycle {
  public static void main(String[] args) {
    ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

    BookDao bookDao = (BookDao) ctx.getBean("bookDao");
    bookDao.save();

    // 注册关闭钩子, 在 JVM 关闭时自动关闭容器
    // ctx.registerShutdownHook();

    // 手动关闭容器
    ctx.close();
  }
}
