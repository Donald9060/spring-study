package org.example.service.impl;

import org.example.dao.LogDao;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 日志服务实现类
 * 处理转账日志记录
 */
@Service
public class LogServiceImpl implements LogService {
  private LogDao logDao;

  @Autowired
  public void setLogDao(LogDao logDao) {
    this.logDao = logDao;
  }

  /**
   * 记录转账日志
   * 使用 REQUIRES_NEW 传播级别, 创建独立的新事务, 确保日志事务与转账事务互不影响
   *
   * @param out    转出账户
   * @param in     转入账户
   * @param money  转账金额
   * @param status 转账状态: true-成功, false-失败
   */
  @Override
  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void log(String out, String in, BigDecimal money, boolean status) {
    try {
      // 参数校验
      if (out == null || in == null || money == null) {
        throw new IllegalArgumentException("日志参数不能为空");
      }

      // 格式化时间戳
      String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

      // 构建日志信息, 包含转账状态
      String statusText = status ? "成功" : "失败";
      String logInfo = String.format("[%s] 转账%s: 从账户 %s 转入账户 %s, 金额: %.2f",
        currentTime, statusText, out, in, money);

      // 记录日志
      logDao.log(logInfo);
    } catch (Exception e) {
      // 日志记录失败时, 打印到控制台, 但不影响主业务
      System.err.println("转账日志记录失败: " + e.getMessage());
    }
  }
}
