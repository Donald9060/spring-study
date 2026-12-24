package org.example;

import org.example.config.SpringConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class AppForThirdBean {
  public static void main(String[] args) {
    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(SpringConfig.class);

    DataSource dataSource = (DataSource) ctx.getBean("dataSource");

    try (Connection connection = dataSource.getConnection();
         Statement statement = connection.createStatement()) {
      statement.execute("create table if not exists user (id int primary key, name varchar(20))");
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}
