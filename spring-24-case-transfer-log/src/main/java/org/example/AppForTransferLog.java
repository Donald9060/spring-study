package org.example;

import org.example.config.SpringConfig;
import org.example.service.AccountService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;

public class AppForTransferLog {
  public static void main(String[] args) {
    ApplicationContext ctx = new AnnotationConfigApplicationContext(SpringConfig.class);

    // 获取账户服务
    AccountService accountService = ctx.getBean(AccountService.class);

    try {
      // 执行转账操作
      System.out.println("开始执行转账...");
      accountService.transfer("张三", "李四", BigDecimal.valueOf(100.0));
      System.out.println("转账操作执行完成");
    } catch (Exception e) {
      System.err.println("转账操作异常: " + e.getMessage());
    }
  }
}
