package org.example.dao.impl;

import org.example.dao.BookDao;

public class BookDaoImpl implements BookDao {
  private int connectionNumber;
  private String databaseName;

  // setter 注入需要提供要注入对象的 set 方法
  public void setConnectionNumber(int connectionNumber) {
    this.connectionNumber = connectionNumber;
  }
  public void setDatabaseName(String databaseName) {
    this.databaseName = databaseName;
  }

  @Override
  public void save() {
    System.out.println("book dao save: " + connectionNumber + " " + databaseName);
  }
}
