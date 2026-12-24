package org.example.dao.impl;

import org.example.dao.ResourcesDao;
import org.springframework.stereotype.Repository;

@Repository
public class ResourcesDaoImpl implements ResourcesDao {
  @Override
  public boolean readResources(String url, String password) {
    // 打印接收到的密码 (AOP 已 trim), 可观察 AOP 对参数的预处理效果
    System.out.println("接收到的密码: [" + password + "]");
    // 模拟校验
    return "root".equals(password);
  }
}
