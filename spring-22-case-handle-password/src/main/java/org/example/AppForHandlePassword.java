package org.example;

import org.example.config.SpringConfig;
import org.example.service.ResourcesService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// 通过 AOP 自动处理传入业务层的字符串参数 (如去除密码前后空格)
public class AppForHandlePassword {
  public static void main(String[] args) {
    ApplicationContext ctx = null;

    try {
      ctx = new AnnotationConfigApplicationContext(SpringConfig.class);

      ResourcesService resourcesService = ctx.getBean(ResourcesService.class);

      // 模拟用户登录
      String url = "http://pan.baidu.com/";
      String password = "  root  ";  // 包含前后空格, AOP 会自动 trim 处理

      boolean loginResult = resourcesService.openURL(url, password);

      // 输出登录结果
      if (loginResult) {
        System.out.println("登录成功");
      } else {
        System.out.println("登录失败");
      }
    } catch (Exception e) {
      System.err.println("程序执行异常: " + e.getMessage());
      e.printStackTrace();
    } finally {
      if (ctx instanceof AnnotationConfigApplicationContext) {
        ((AnnotationConfigApplicationContext) ctx).close();
      }
    }
  }
}
