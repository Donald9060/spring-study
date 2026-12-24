package org.example.factory;

import org.example.dao.OrderDao;
import org.example.dao.impl.OrderDaoImpl;

// 静态工厂创建对象
public class OrderDaoFactory {
  public static OrderDao createOrderDao() {
    System.out.println("静态工厂创建对象 ...");
    return new OrderDaoImpl();
  }
}
