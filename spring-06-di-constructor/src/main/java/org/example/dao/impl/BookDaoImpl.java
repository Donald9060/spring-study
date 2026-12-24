package org.example.dao.impl;

import org.example.dao.BookDao;

public class BookDaoImpl implements BookDao {
  private final int connectionNumber;
  private final String databaseName;

  public BookDaoImpl(int connectionNumber, String databaseName) {
    this.connectionNumber = connectionNumber;
    this.databaseName = databaseName;
  }

  @Override
  public void save() {
    System.out.println("book dao save: " + connectionNumber + " " + databaseName);
  }
}
