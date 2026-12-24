package org.example.dao.impl;

import org.example.dao.UserDao;

public class UserDaoImpl implements UserDao {
  public UserDaoImpl() {
    System.out.println("user constructor");
  }

  @Override
  public void save() {
    System.out.println("user dao save ...");
  }
}
