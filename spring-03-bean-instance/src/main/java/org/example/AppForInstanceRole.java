package org.example;

import org.example.dao.RoleDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppForInstanceRole {
  public static void main(String[] args) {
    ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

    RoleDao roleDao = (RoleDao) ctx.getBean("roleDao");
    roleDao.save();
  }
}
