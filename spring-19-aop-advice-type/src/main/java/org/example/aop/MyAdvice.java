package org.example.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

// 通知类必须配置成 Spring 管理的 bean
@Component
// 设置当前类为切面类 (切面 = 切入点 + 通知)
@Aspect
public class MyAdvice {
  // 定义切入点, 匹配 BookDao.select() 方法
  @Pointcut("execution(int org.example.dao.BookDao.select())")
  private void selectPointcut() {}

  // 前置通知: 在目标方法执行前运行
  @Before("selectPointcut()")
  public void before() {
    System.out.println("before advice ...");
  }

  // 最终通知: 无论目标方法是否抛出异常, 都会在目标方法执行结束后执行
  @After("selectPointcut()")
  public void after() {
    System.out.println("after advice ...");
  }

  // 环绕通知: 可以控制目标方法的执行时机和次数, 可修改参数/返回值
  // 需要手动调用 joinPoint.proceed() 来执行目标方法
  @Around("selectPointcut()")
  public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
    System.out.println("around before advice ...");
    // 调用原始目标方法, 获取返回值
    Object result = joinPoint.proceed();
    System.out.println("around after advice ...");

    return result;
  }

  // 后置返回通知: 仅在目标方法正常执行并返回结果后执行 (异常时不执行)
  @AfterReturning("selectPointcut()")
  public void afterReturning() {
    System.out.println("after returning advice ...");
  }

  // 后置异常通知: 仅在目标方法抛出异常时执行 (正常返回时不执行)
  @AfterThrowing("selectPointcut()")
  public void afterThrowing() {
    System.out.println("after throwing advice ...");
  }
}
