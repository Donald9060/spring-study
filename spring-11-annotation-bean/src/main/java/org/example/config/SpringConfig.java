package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// @Configuration 注解用于设定当前类为配置类
// @ComponentScan 注解用于设定扫描路径, 多个路径请用数组格式 (Spring 4.3+ 也支持重复标注)
@Configuration
@ComponentScan({"org.example.service", "org.example.dao"})
public class SpringConfig {
}
