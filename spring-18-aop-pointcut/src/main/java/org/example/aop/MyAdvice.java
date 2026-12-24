package org.example.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
// 设置当前类为切面类
@Aspect
public class MyAdvice {
  // 定义切入点, @Pointcut 注解要求配置在方法上方
  /*
  切入点表达式说明:
    *: 单个独立的任意符号, 可以独立出现, 也可以作为前缀或者后缀的匹配符出现
    ..: 多个连续的任意符号, 可以独立出现, 常用于简化包名与参数的书写
    +: 专用于匹配子类类型

  当前表达式: execution(* *..*BookDao+.*(..))
    - 第一个 *: 匹配任意返回值类型
    - *..: 匹配任意包路径
    - *BookDao+: 匹配以 BookDao 结尾的类及其子类
    - .*: 匹配任意方法名
    - (..): 匹配任意参数列表
   */
  @Pointcut("execution(* *..*BookDao+.*(..))")
  private void bookDaoPointcut() {}

  // 前置通知: 在目标方法执行前运行
  @Before("bookDaoPointcut()")
  public void beforeMethod() {
    System.out.println("AOP 前置通知 - 执行时间: " + System.currentTimeMillis());
  }
}
