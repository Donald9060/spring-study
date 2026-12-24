package org.example.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class MyAdvice {
  /*
  定义切入点, 匹配 service 包下所有 Service 接口/类的双参数方法
  execution 表达式: boolean org.example.service.*Service.*(*,*)
    - boolean: 匹配返回值为 boolean 类型的方法
    - org.example.service.*Service: 匹配 service 包下以 Service 结尾的接口/类
    - .*(*,*): 匹配任意方法名且有两个参数的方法
   */
  @Pointcut("execution(boolean org.example.service.*Service.*(*,*))")
  private void serviceMethodPointcut() {}

  /*
  环绕通知: 自动去除字符串参数的首尾空格
    - 主要用于处理用户输入数据的预处理, 如登录验证等场景
    - 确保传入 service 层的字符串参数都是 trim 后的干净数据
   */
  @Around("MyAdvice.serviceMethodPointcut()")
  public Object trimStringParameters(ProceedingJoinPoint pjp) throws Throwable {
    Object[] args = pjp.getArgs();

    // 遍历所有参数, 对字符串类型参数进行 trim 处理
    for (int i = 0; i < args.length; i++) {
      // 判断参数是否为字符串类型
      if (args[i] instanceof String) {
        args[i] = ((String) args[i]).trim();
      }
    }

    // 使用处理后的参数调用目标方法
    return pjp.proceed(args);
  }
}
