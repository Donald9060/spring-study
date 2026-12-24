package org.example.dao.impl;

import org.example.dao.BookDao;
import org.springframework.stereotype.Repository;

@Repository
public class BookDaoImpl implements BookDao {
  @Override
  public String findName(Integer id, String password) {
    System.out.println("book name is: " + id);
    return "bookName";
  }
}
