package org.example.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class MyAdvice {
  /*
  定义切入点, 匹配 BookDaoImpl.findName() 方法
  execution 表达式: * org.example.dao.impl.BookDaoImpl.findName(..)
    - 第一个 *: 匹配任意返回值类型
    - BookDaoImpl.findName: 匹配指定类的 findName 方法
    - (..): 匹配任意参数列表
   */
  @Pointcut("execution(* org.example.dao.impl.BookDaoImpl.findName(..))")
  private void findNamePointcut() {}

  /*
  前置通知: 在目标方法执行前运行
  JoinPoint: 连接点对象, 用于获取目标方法的相关信息
    - 必须作为通知方法的第一个参数
    - 可用于获取方法参数, 方法签名等信息
   */
  @Before("findNamePointcut()")
  public void before(JoinPoint jp) {
    Object[] args = jp.getArgs();
    System.out.println("前置通知 - 方法参数: " + Arrays.toString(args));
    System.out.println("before advice ...");
  }

  // 最终通知: 在目标方法执行后运行 (无论是否有异常)
  @After("findNamePointcut()")
  public void after(JoinPoint jp) {
    Object[] args = jp.getArgs();
    System.out.println("最终通知 - 方法参数: " + Arrays.toString(args));
    System.out.println("after advice ...");
  }

  /*
  环绕通知: 可以控制目标方法的执行
  ProceedingJoinPoint: 继承自 JoinPoint, 提供 proceed() 方法执行目标方法
   */
  @Around("findNamePointcut()")
  public Object around(ProceedingJoinPoint pjp) throws Throwable {
    Object result;
    try {
      System.out.println("环绕通知 - 前置处理");
      result = pjp.proceed();
      System.out.println("环绕通知 - 后置处理");
    } catch (Throwable throwable) {
      System.out.println("环绕通知 - 异常处理: " + throwable.getMessage());
      throw throwable; // 重新抛出原始异常
    }
    return result;
  }

  /*
  后置返回通知: 在目标方法正常返回后执行
    - returning: 指定用于接收返回值的参数名 (必须与方法参数名 result 一致)
    - 参数类型: 可匹配目标方法返回值类型, 或其父类型 (如 Object)
  pointcut 和 value 功能完全等价, 可以提高可读性
   */
  @AfterReturning(pointcut = "findNamePointcut()", returning = "result")
  public void afterReturning(String result) {
    System.out.println("返回通知 - 返回值: " + result);
  }

  /*
  后置异常通知: 在目标方法抛出异常时执行
    - throwing: 指定用于接收异常的参数名 (必须与方法参数名 e 一致)
    - 参数类型: 可匹配抛出的异常类型, 或其父类型 (如 Exception/Throwable)
   */
  @AfterThrowing(value = "findNamePointcut()", throwing = "e")
  public void afterThrowing(Throwable e) {
    System.out.println("异常通知 - 异常信息: " + e.getMessage());
  }
}
