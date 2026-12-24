package org.example.service;

import java.math.BigDecimal;

/**
 * 日志服务接口
 */
public interface LogService {
  /**
   * 记录转账日志
   * 使用独立的事务, 与转账事务隔离, 确保无论转账是否成功, 日志都能正确记录
   * REQUIRES_NEW: 创建一个新的事务, 如果当前存在事务, 则挂起当前事务
   *
   * @param out    转出账户
   * @param in     转入账户
   * @param money  转账金额
   * @param status 转账状态: true-成功, false-失败
   */
  void log(String out, String in, BigDecimal money, boolean status);
}
