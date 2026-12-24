package org.example.factory;

import org.example.dao.RoleDao;
import org.example.dao.impl.RoleDaoImpl;
import org.springframework.beans.factory.FactoryBean;

public class RoleDaoFactoryBean implements FactoryBean<RoleDao> {
  @Override
  public RoleDao getObject() throws Exception {
    System.out.println("FactoryBean 实例化 bean ...");
    return new RoleDaoImpl();
  }

  @Override
  public Class<?> getObjectType() {
    return RoleDao.class;
  }
}
