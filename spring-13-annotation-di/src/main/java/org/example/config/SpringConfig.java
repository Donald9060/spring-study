package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("org.example")
// 使用 @PropertySource 注解加载 properties 文件
// 注意: 多文件请使用数组格式配置 (也支持重复标注); 早期版本不支持通配符, Spring 6.1+ 已支持通配符模式
@PropertySource("classpath:jdbc.properties")
public class SpringConfig {
}
