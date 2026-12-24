package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
// 注解包扫描
@ComponentScan("org.example")
// 开启 AOP 功能
@EnableAspectJAutoProxy
public class SpringConfig {
}
