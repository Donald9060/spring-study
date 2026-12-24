package org.example.factory;

import org.example.dao.UserDao;
import org.example.dao.impl.UserDaoImpl;

// 实例工厂创建对象
public class UserDaoFactory {
  public UserDao createUserDao() {
    System.out.println("实例工厂创建对象 ...");
    return new UserDaoImpl();
  }
}
