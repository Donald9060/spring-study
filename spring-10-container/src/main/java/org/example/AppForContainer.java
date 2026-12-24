package org.example;

import org.example.dao.BookDao;
import org.example.dao.UserDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppForContainer {
  public static void main(String[] args) {
    ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

    // runBookDao(ctx);
    runUserDao(ctx);
  }

  // 封装 bookDao 的获取过程
  public static void runBookDao(ApplicationContext ctx) {
    // 使用 bean 名称获取
    BookDao bookDao1 = (BookDao) ctx.getBean("bookDao");
    bookDao1.save();

    // 使用 bean 名称获取并指定类型
    BookDao bookDao2 = ctx.getBean("bookDao", BookDao.class);
    bookDao2.save();

    // 使用 bean 类型获取
    BookDao bookDao3 = ctx.getBean(BookDao.class);
    bookDao3.save();
  }

  public static void runUserDao(ApplicationContext ctx) {
    UserDao userDao = ctx.getBean(UserDao.class);
    userDao.save();
  }
}
