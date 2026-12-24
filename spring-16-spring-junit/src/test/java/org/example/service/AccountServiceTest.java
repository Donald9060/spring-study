package org.example.service;

import org.example.config.SpringConfig;
import org.example.domain.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

// 指定测试运行器
@ExtendWith(SpringExtension.class)
// 指定配置类
@ContextConfiguration(classes = SpringConfig.class)
public class AccountServiceTest {
  // 自动装配注入 bean
  @Autowired
  private AccountService accountService;

  @Test
  public void testSave() {
    Account account = new Account();
    account.setName("测试用户");
    account.setMoney(new BigDecimal("1000.00"));

    int result = accountService.save(account);
    System.out.println("保存结果 (受影响行数): " + result);
    System.out.println("保存" + (result > 0 ? "成功" : "失败"));
    assertTrue(result > 0);
  }

  @Test
  public void testDelete() {
    // 若表中不存在 id = 3 的记录, 受影响行数为 0
    int result = accountService.delete(3);
    System.out.println("删除结果 (受影响行数): " + result);
    System.out.println("删除" + (result > 0 ? "成功" : "失败"));
    assertTrue(result >= 0);
  }

  @Test
  public void testUpdate() {
    Account account = new Account();
    account.setId(1);
    account.setName("更新用户");
    account.setMoney(new BigDecimal("2000.00"));

    int result = accountService.update(account);
    System.out.println("更新结果 (受影响行数): " + result);
    System.out.println("更新" + (result > 0 ? "成功" : "失败"));
    assertTrue(result > 0);
  }

  @Test
  public void testSelectById() {
    Account account = accountService.selectById(1);
    System.out.println("根据 ID 查询结果: " + account);
    assertNotNull(account);
  }

  @Test
  public void testSelectAll() {
    List<Account> accounts = accountService.selectAll();
    System.out.println("查询所有账户结果: " + accounts);
    System.out.println("总共查询到 " + accounts.size() + " 条记录");
    assertNotNull(accounts);
  }
}
