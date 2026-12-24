package org.example.service;

import java.math.BigDecimal;

public interface AccountService {
  /**
   * 转账操作
   *
   * @param out   转出方
   * @param in    转入方
   * @param money 金额
   */
  void transfer(String out, String in, BigDecimal money);
}
