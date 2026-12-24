package org.example.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

// 通知类必须配置成 Spring 管理的 bean
@Component
// 设置当前类为切面类
@Aspect
public class MyAdvice {
  // 匹配业务层的所有方法
  // execution 表达式: * org.example.service.AccountService.*(..)
  //  - 第一个 *: 匹配任意返回值类型
  //  - AccountService.*: 匹配 AccountService 接口的所有方法
  //  - (..): 匹配任意参数列表
  @Pointcut("execution(* org.example.service.AccountService.*(..))")
  private void servicePointcut() {}

  // 环绕通知: 用于测试方法执行性能
  @Around("servicePointcut()")
  public Object measurePerformance(ProceedingJoinPoint pjp) throws Throwable {
    // 获取方法签名信息
    Signature signature = pjp.getSignature();
    // 获取类名 (接口名)
    String className = signature.getDeclaringTypeName();
    // 获取方法名
    String methodName = signature.getName();

    Object result = null;
    long startTime = System.currentTimeMillis();

    // 执行 10000 次性能测试
    for (int i = 0; i < 10000; i++) {
      result = pjp.proceed();
    }

    long endTime = System.currentTimeMillis();
    System.out.println("性能测试结果 - " + className + "." + methodName +
      " 万次执行耗时: " + (endTime - startTime) + "ms");

    return result;
  }
}
