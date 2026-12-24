package org.example.service.impl;

import org.example.dao.AccountDao;
import org.example.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountServiceImpl implements AccountService {
  private AccountDao accountDao;

  @Autowired
  public void setAccountDao(AccountDao accountDao) {
    this.accountDao = accountDao;
  }

  /*
  转账业务方法, 使用 @Transactional 注解确保事务一致性
    - 注意: Spring 默认只对 RuntimeException 和 Error 进行事务回滚
    - 如果需要对检查异常也进行回滚, 需要配置 rollbackFor 属性
   */
  @Transactional(rollbackFor = Exception.class)
  @Override
  public void transfer(String out, String in, BigDecimal money) {
    // 参数有效性校验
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
    } catch (Exception e) {
      // 记录异常日志
      System.err.println("转账失败: " + e.getMessage());
      throw e; // 重新抛出异常以触发事务回滚
    }
  }
}
