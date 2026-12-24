package org.example.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

// 切面类必须配置成 Spring 管理的 bean
@Component
// 设置当前类为切面类
@Aspect
public class MyAdvice {
  // 定义切入点, 匹配 BookDao 接口的 save 方法
  // execution 表达式: 修饰符 返回值 包名.类名.方法名 (参数)
  @Pointcut("execution(void org.example.dao.BookDao.save())")
  private void savePointcut() {}

  // 前置通知: 在目标方法执行前运行
  @Before("savePointcut()")
  public void beforeSave() {
    System.out.println("执行时间: " + System.currentTimeMillis());
  }
}
