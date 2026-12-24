package org.example.service.impl;

import org.example.dao.AccountDao;
import org.example.service.AccountService;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountServiceImpl implements AccountService {
  private AccountDao accountDao;
  private LogService logService;

  @Autowired
  public void setAccountDao(AccountDao accountDao) {
    this.accountDao = accountDao;
  }

  @Autowired
  public void setLogService(LogService logService) {
    this.logService = logService;
  }

  /**
   * 转账操作
   * 转账事务与日志事务独立 (日志使用 REQUIRES_NEW 独立事务), 转账回滚不影响已记录的日志
   *
   * @param out   转出账户
   * @param in    转入账户
   * @param money 转账金额
   */
  @Transactional(rollbackFor = Exception.class)
  @Override
  public void transfer(String out, String in, BigDecimal money) {
    // 参数校验
    if (out == null || in == null || money == null || money.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("转账参数无效");
    }

    if (out.equals(in)) {
      throw new IllegalArgumentException("转出和转入账户不能相同");
    }

    try {
      // 转出: 账户不存在或余额不足时, 受影响行数为 0
      int outRows = accountDao.outMoney(out, money);
      if (outRows != 1) {
        throw new RuntimeException("转出失败: 账户不存在或余额不足");
      }

      // 转入: 账户不存在时, 受影响行数为 0
      int inRows = accountDao.inMoney(in, money);
      if (inRows != 1) {
        throw new RuntimeException("转入失败: 账户不存在");
      }

      // 转账成功, 记录成功日志 (独立事务, 不受转账事务影响)
      logService.log(out, in, money, true);
    } catch (Exception e) {
      // 转账失败, 记录失败日志 (独立事务, 不受转账事务回滚影响)
      logService.log(out, in, money, false);

      // 重新抛出异常, 触发转账事务回滚
      throw e;
    }
  }
}
