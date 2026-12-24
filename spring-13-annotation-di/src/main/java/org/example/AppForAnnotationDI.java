package org.example;

import org.example.config.SpringConfig;
import org.example.service.BookService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppForAnnotationDI {
  public static void main(String[] args) {
    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(SpringConfig.class);

    BookService bookService = ctx.getBean(BookService.class);
    bookService.save();
  }
}
