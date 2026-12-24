package org.example.dao.impl;

import org.example.dao.BookDao;
import org.springframework.stereotype.Repository;

@Repository
public class BookDaoImpl implements BookDao {
  @Override
  public int select() {
    System.out.println("book dao select ...");
    // int i = 1 / 0;
    return 100;
  }
}
