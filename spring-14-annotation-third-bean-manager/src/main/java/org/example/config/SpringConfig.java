package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
// 使用 @ComponentScan 注解扫描指定的两个包 (config 与 dao) 中的所有类
@ComponentScan({"org.example.config", "org.example.dao"})
// 另一种方式: 使用 @Import 注解手动导入配置类 (此注解只能添加一次, 多个数据请用数组格式)
// @Import({JdbcConfig.class})
public class SpringConfig {
}
