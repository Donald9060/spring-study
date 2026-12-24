# spring-study

## 目录

1. [初识 Spring](#1-初识-spring)
2. [Spring 系统架构](#2-spring-系统架构)
3. [核心概念](#3-核心概念)
4. [IoC](#4-ioc) · `spring-01`
5. [DI](#5-di) · `spring-01`
6. [bean 基础配置](#6-bean-基础配置) · `spring-02`
7. [bean 别名配置](#7-bean-别名配置) · `spring-02`
8. [bean 作用域配置](#8-bean-作用域配置) · `spring-02`
9. [bean 实例化](#9-bean-实例化) · `spring-03`
10. [bean 生命周期](#10-bean-生命周期) · `spring-04`
11. [依赖注入方式](#11-依赖注入方式) · `spring-05` / `spring-06`
12. [依赖自动装配](#12-依赖自动装配) · `spring-07`
13. [集合注入](#13-集合注入) · `spring-08`
14. [第三方资源配置管理](#14-第三方资源配置管理) · `spring-09`
15. [加载 properties 文件](#15-加载-properties-文件) · `spring-09` / `spring-13`
16. [容器](#16-容器) · `spring-10`
17. [注解开发](#17-注解开发) · `spring-11`
18. [纯注解开发（重点）](#18-纯注解开发重点) · `spring-11`
19. [bean 管理](#19-bean-管理) · `spring-12`
20. [依赖注入](#20-依赖注入) · `spring-13`
21. [第三方 bean 管理](#21-第三方-bean-管理) · `spring-14`
22. [第三方 bean 依赖注入](#22-第三方-bean-依赖注入) · `spring-14`
23. [整合 MyBatis](#23-整合-mybatis) · `spring-15`
24. [整合 JUnit](#24-整合-junit) · `spring-16`
25. [AOP 简介](#25-aop-简介)
26. [AOP 入门案例](#26-aop-入门案例) · `spring-17`
27. [AOP 工作流程](#27-aop-工作流程)
28. [AOP 核心概念](#28-aop-核心概念)
29. [AOP 切入点表达式](#29-aop-切入点表达式) · `spring-18`
30. [AOP 通知类型](#30-aop-通知类型) · `spring-19`
31. [AOP 案例：接口执行效率](#31-aop-案例接口执行效率) · `spring-20`
32. [AOP 通知获取数据](#32-aop-通知获取数据) · `spring-21`
33. [AOP 案例：密码处理](#33-aop-案例密码处理) · `spring-22`
34. [通知执行顺序（重点）](#34-通知执行顺序重点)
35. [Spring 事务简介](#35-spring-事务简介) · `spring-23`
36. [Spring 事务角色](#36-spring-事务角色) · `spring-23`
37. [事务配置](#37-事务配置) · `spring-23` / `spring-24`

## 1. 初识 Spring

- Spring 框架是一个开源的 Java 平台，用于构建企业级应用程序。它提供了一种轻量级的、基于组件的架构，用于开发可扩展、可维护的应用程序
- Spring 框架的核心是依赖注入（DI）和面向切面编程（AOP）。它还提供了其他功能，如事务管理，数据访问，Web 开发等

## 2. Spring 系统架构

- Data Access/Integration：提供了对数据访问与集成的支持，包括 JDBC，ORM（如 Hibernate，MyBatis 等集成），OXM，JMS 和 Transactions（事务管理）等（缓存抽象位于 `spring-context`，第三方缓存集成支持属于 `spring-context-support`）
- Web：提供了对 Web 开发的支持，包括 Spring MVC，Spring WebFlux 等
- AOP：提供了对面向切面编程（Spring AOP）的基础支持，用于将横切关注点（如日志记录，性能监控等）从业务逻辑中分离出来
- Aspects（`spring-aspects`）：专门提供与 AspectJ 框架的集成支持
- Core Container：提供了 Spring 框架的核心容器，包括依赖注入（DI）和 bean 生命周期管理等
- Test：提供了对测试的支持，包括 JUnit，TestNG 等测试框架

## 3. 核心概念

- IoC（Inversion of Control）：控制反转，是一种设计原则，用于解耦组件之间的依赖关系。Spring 框架通过 DI 实现了 IoC，允许开发人员将对象的创建和管理交给 Spring 容器来处理
- DI（Dependency Injection）：依赖注入，是一种实现 IoC 的机制，用于将依赖的对象注入到目标对象中。Spring 框架支持构造函数注入，Setter 方法注入和字段注入等方式
- Bean：在 Spring 框架中，所有的组件都是 Bean。Bean 是一个普通的 Java 对象，它可以被 Spring 容器管理和装配。Bean 可以是任何 Java 对象，包括业务逻辑组件，数据访问组件，Web 组件等
- Bean 容器：Bean 容器是 Spring 框架的核心组件，用于管理和装配 Bean。Spring 框架提供了多种 Bean 容器的实现，包括 ApplicationContext 等

## 4. IoC

1. 导入 Spring 坐标

   ```xml
   <dependency>
     <groupId>org.springframework</groupId>
    <artifactId>spring-context</artifactId>
    <version>7.0.12</version>
   </dependency>
   ```

2. 定义 Spring 管理的类

   - BookDao 接口和 BookDaoImpl 实现类

     ```java
     public interface BookDao {
       void save();
     }

     public class BookDaoImpl implements BookDao {
       public void save() {
         System.out.println("book dao save ...");
       }
     }
     ```

   - BookService 接口和 BookServiceImpl 实现类

     ```java
     public interface BookService {
       void save();
     }

     public class BookServiceImpl implements BookService {
       private BookDao bookDao = new BookDaoImpl();

       public void save() {
         System.out.println("book service save ...");
         bookDao.save();
       }
     }
     ```

3. 创建 Spring 配置文件，配置对应类作为 Spring 管理的 bean 对象

   ```xml
   <?xml version="1.0" encoding="UTF-8"?>
   <beans xmlns="http://www.springframework.org/schema/beans"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd">

     <!--
       id: bean 的唯一标识, 不能重复
       class: bean 的全类名
      -->
     <bean id="bookDao" class="org.example.dao.impl.BookDaoImpl"/>
   </beans>
   ```

4. 初始化 IoC 容器（Spring 核心容器），通过容器获取 bean

   ```java
   package org.example;

   import org.example.dao.BookDao;
   import org.springframework.context.ApplicationContext;
   import org.springframework.context.support.ClassPathXmlApplicationContext;

   public class App {
     public static void main(String[] args) {
       // 获取 IoC 容器
       ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

       // 通过 IoC 容器获取 bean 实例
       BookDao bookDao = (BookDao) ctx.getBean("bookDao");
       bookDao.save();
     }
   }
   ```

## 5. DI

1. 删除使用 new 的形式创建对象的代码

   ```java
   public class BookServiceImpl implements BookService {
     private BookDao bookDao;

     public void save() {
       System.out.println("book service save ...");
       bookDao.save();
     }
   }
   ```

2. 提供依赖对象对应的 setter 方法

   ```java
   public class BookServiceImpl implements BookService {
     private BookDao bookDao;

     public void save() {
       System.out.println("book service save ...");
       bookDao.save();
     }

     // 通过 setter 方法注入, 由 IoC 容器调用
     public void setBookDao(BookDao bookDao) {
       this.bookDao = bookDao;
     }
   }
   ```

3. 配置 service 与 dao 之间的关系

   ```xml
   <?xml version="1.0" encoding="UTF-8"?>
   <beans xmlns="http://www.springframework.org/schema/beans"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd">

     <!--
       id: bean 的唯一标识, 不能重复
       class: bean 的全类名
      -->
     <bean id="bookDao" class="org.example.dao.impl.BookDaoImpl"/>

     <!-- DI: 依赖注入 -->
     <bean id="bookService" class="org.example.service.impl.BookServiceImpl">
       <!--
         name: 注入的属性名, setter 方法的属性名
         ref: 注入的 bean 的 id
        -->
       <property name="bookDao" ref="bookDao"/>
     </bean>
   </beans>
   ```

## 6. bean 基础配置

| 类别 | 描述 |
| --- | --- |
| 名称 | bean |
| 类型 | 标签 |
| 所属 | beans 标签 |
| 功能 | 定义 Spring 核心容器管理的对象 |
| 格式 | `<beans><bean/><bean></bean></beans>` |
| 属性 | id：bean 的唯一标识，不能重复<br>class：bean 的全类名 |
| 范例 | `<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl"/>` |

## 7. bean 别名配置

| 类别 | 描述 |
| --- | --- |
| 名称 | name |
| 类型 | 属性 |
| 所属 | bean 标签 |
| 功能 | 定义 bean 的别名，可定义多个，使用逗号（`,`），分号（`;`），空格（` `）分隔 |
| 范例 | `<bean id="bookDao" name="bookDao1, bookDao2" class="org.example.dao.impl.BookDaoImpl"/>` |

## 8. bean 作用域配置

| 类别 | 描述 |
| --- | --- |
| 名称 | scope |
| 类型 | 属性 |
| 所属 | bean 标签 |
| 功能 | 定义 bean 的作用域，可选值有 singleton（默认），prototype |
| 范例 | `<bean id="bookDao" name="dao1, dao2" class="org.example.dao.impl.BookDaoImpl" scope="prototype"/>` |

**说明**

- singleton：单例作用域，容器中仅存在一个 bean 实例，所有对该 bean 的请求都将返回同一个实例
- prototype：原型作用域，每次请求该 bean 时，容器都会创建一个新的 bean 实例

## 9. bean 实例化

### 9.1 构造方法（常用）

- 提供可访问的构造方法

```java
public class BookDaoImpl implements BookDao {
  public BookDaoImpl() {
    System.out.println("book dao constructor ...");
  }

  public void save() {
    System.out.println("book dao save ...");
  }
}
```

- 配置

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl"/>
```

### 9.2 静态工厂

- 静态工厂

```java
// 静态工厂创建对象
public class OrderDaoFactory {
  public static OrderDao createOrderDao() {
    System.out.println("静态工厂创建对象 ...");
    return new OrderDaoImpl();
  }
}
```

- 配置

```xml
<bean id="orderDao" class="org.example.factory.OrderDaoFactory" factory-method="createOrderDao"/>
```

### 9.3 实例工厂

- 实例工厂

```java
public class UserDaoFactory {
  public UserDao createUserDao() {
    System.out.println("实例工厂创建对象 ...");
    return new UserDaoImpl();
  }
}
```

- 配置

```xml
<bean id="userDaoFactory" class="org.example.factory.UserDaoFactory"/>
<bean id="userDao" factory-bean="userDaoFactory" factory-method="createUserDao"/>
```

### 9.4 FactoryBean

- FactoryBean

```java
public class RoleDaoFactoryBean implements FactoryBean<RoleDao> {
  @Override
  public RoleDao getObject() throws Exception {
    System.out.println("FactoryBean 实例化 bean ...");
    return new RoleDaoImpl();
  }

  @Override
  public Class<?> getObjectType() {
    return RoleDao.class;
  }
}
```

- 配置

```xml
<bean id="roleDao" class="org.example.factory.RoleDaoFactoryBean"/>
```

## 10. bean 生命周期

### 10.1 生命周期控制

- 提供生命周期控制方法

```java
public class BookDaoImpl implements BookDao {
  public void save() {
    System.out.println("book dao save ...");
  }

  // bean 初始化方法
  public void init() {
    System.out.println("book dao init ...");
  }

  // bean 销毁方法
  public void destroy() {
    System.out.println("book dao destroy ...");
  }
}
```

- 配置生命周期控制方法

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl" init-method="init" destroy-method="destroy"/>
```

- 实现 InitializingBean，DisposableBean 接口

```java
public class BookServiceImpl implements BookService, InitializingBean, DisposableBean {
  private BookDao bookDao;

  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }

  public void save() {
    System.out.println("book service save ...");
  }

  // afterPropertiesSet 方法会在所有属性设置完毕后调用
  @Override
  public void afterPropertiesSet() {
    System.out.println("book service init ...");
  }

  // destroy 方法会在容器关闭时调用
  @Override
  public void destroy() {
    System.out.println("book service destroy ...");
  }
}
```

### 10.2 生命周期

- 初始化容器
  - 创建对象（内存分配）
  - 执行构造方法
  - 执行属性注入（set 操作）
  - 执行 bean 初始化方法
- 使用 bean
  - 执行业务操作
- 关闭/销毁容器
  - 执行 bean 销毁方法

### 10.3 销毁时机

- 容器关闭前触发 bean 的销毁（仅适用于 `singleton` 单例 bean；`prototype` 原型 bean 的销毁不由容器自动管理）
- 关闭容器方式
  - 手工关闭容器
    - `ConfigurableApplicationContext` 接口 `close()` 操作
  - 注册关闭钩子，在虚拟机退出前先关闭容器再退出虚拟机
    - `ConfigurableApplicationContext` 接口 `registerShutdownHook()` 操作

```java
public class AppForLifeCycle {
  public static void main(String[] args) {
    ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

    ctx.close();
  }
}
```

## 11. 依赖注入方式

### 11.1 `setter` 注入

**引用类型**

- 在 bean 中定义引用类型属性并提供可访问的 `set` 方法

```java
public class BookServiceImpl implements BookService {
  private BookDao bookDao;

  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }
}
```

- 配置中使用 `property` 标签 `ref` 属性注入引用类型对象

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl"/>

<bean id="bookService" class="org.example.service.impl.BookServiceImpl">
  <property name="bookDao" ref="bookDao"/>
</bean>
```

**简单类型**

- 在 bean 中定义简单类型属性并提供可访问的 `set` 方法

```java
public class BookDaoImpl implements BookDao {
  private int connectionNumber;
  private String databaseName;

  // setter 注入需要提供要注入对象的 set 方法
  public void setConnectionNumber(int connectionNumber) {
    this.connectionNumber = connectionNumber;
  }
  public void setDatabaseName(String databaseName) {
    this.databaseName = databaseName;
  }

  public void save() {
    System.out.println("book dao save: " + connectionNumber + " " + databaseName);
  }
}
```

- 配置中使用 `property` 标签 `value` 属性注入简单类型对象

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl">
  <!--
    property: 注入属性
      - name: 注入的属性名, 实际是 set 方法对应的名称
      - value: 注入简单类型的值
   -->
  <property name="connectionNumber" value="1"/>
  <property name="databaseName" value="mysql"/>
</bean>
```

### 11.2 构造器注入

**引用类型**

- 在 bean 中定义引用类型属性并提供可访问的构造方法

```java
public class BookServiceImpl implements BookService {
  private BookDao bookDao;

  public BookServiceImpl(BookDao bookDao) {
    this.bookDao = bookDao;
  }
}
```

- 配置中使用 `constructor-arg` 标签 `ref` 属性注入引用类型对象

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl"/>

<bean id="bookService" class="org.example.service.impl.BookServiceImpl">
  <constructor-arg name="bookDao" ref="bookDao"/>
</bean>
```

**简单类型**

- 在 bean 中定义简单类型属性并提供可访问的构造方法

```java
public class BookDaoImpl implements BookDao {
  private int connectionNumber;
  private String databaseName;

  public BookDaoImpl(int connectionNumber, String databaseName) {
    this.connectionNumber = connectionNumber;
    this.databaseName = databaseName;
  }

  public void save() {
    System.out.println("book dao save: " + connectionNumber + " " + databaseName);
  }
}
```

- 配置中使用 `constructor-arg` 标签 `value` 属性注入简单类型对象

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl">
  <!--
    constructor-arg: 注入构造方法参数
      - name: 注入的参数名, 实际是构造方法参数名
      - value: 注入简单类型的值
   -->
  <constructor-arg name="connectionNumber" value="1"/>
  <constructor-arg name="databaseName" value="mysql"/>
</bean>
```

**参数适配**

- 配置中使用 `constructor-arg` 标签 `type` 属性设置按形参类型注入

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl">
  <!--
    constructor-arg: 注入构造方法参数
      - type: 指定构造方法参数类型 (简单类型与引用类型均适用, 用于区分重载构造方法), 可以是全限定类名或简单类名
   -->
  <constructor-arg value="1" type="int"/>
  <constructor-arg value="mysql" type="java.lang.String"/>
</bean>
```

- 配置中使用 `constructor-arg` 标签 `index` 属性设置按形参位置注入

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl">
  <!--
    constructor-arg: 注入构造方法参数
      - index: 注入参数的索引, 从 0 开始
   -->
  <constructor-arg value="1" index="0"/>
  <constructor-arg value="mysql" index="1"/>
</bean>
```

- `index`，`type`，`name` 可组合使用以精确定位构造参数（`spring-06` 模块的实际写法）

```xml
<bean id="bookDao" class="org.example.dao.impl.BookDaoImpl">
  <constructor-arg index="0" type="int" name="connectionNumber" value="1"/>
  <constructor-arg index="1" type="java.lang.String" name="databaseName" value="mysql"/>
</bean>
```

**依赖注入方式选择**

- `setter` 注入：适用于可选依赖或需要重新注入的场景，存在未注入导致 `null` 对象的风险
- `构造器` 注入（推荐）：适用于强制依赖，Spring 官方倡导使用构造器注入，可确保对象的完整性并支持 `final` 不可变字段

## 12. 依赖自动装配

IoC 容器根据 bean 所依赖的资源在容器中自动查找并注入到 bean 中的过程称为自动装配

- 自动装配方式
  - `按类型`（byType）：使用按类型装配时必须保障容器中相同类型的 bean 唯一，推荐使用
  - `按名称`（byName）：使用按名称装配时必须保障容器中具有指定名称的 bean，因变量名与配置耦合，不推荐使用
  - `按构造方法`（constructor）：自动查找容器中与构造器参数类型相同的 bean 进行装配

- 配置中使用 `bean` 标签 `autowire` 属性设置自动装配的类型

```xml
<!-- byType 装配按类型查找, 被依赖的 bean 可以不指定 id -->
<bean class="org.example.dao.impl.BookDaoImpl"/>

<bean id="bookService" class="org.example.service.impl.BookServiceImpl" autowire="byType"/>
```

**说明**

- 自动装配用于引用类型依赖注入，不能对简单类型进行操作
- 自动装配优先级低于 `setter 注入` 与 `构造器注入`，同时出现时自动装配配置失效

## 13. 集合注入

- 注入 `数组` 对象

```xml
<property name="array">
  <array>
    <value>1</value>
    <value>2</value>
    <value>3</value>
  </array>
</property>
```

- 注入 `List` 对象（重点）

```xml
<property name="list">
  <list>
    <value>张三</value>
    <value>李四</value>
    <value>王五</value>
  </list>
</property>
```

- 注入 `Set` 对象

```xml
<property name="set">
  <set>
    <value>张三</value>
    <value>李四</value>
    <value>王五</value>
  </set>
</property>
```

- 注入 `Map` 对象（重点）

```xml
<property name="map">
  <map>
    <entry key="country" value="中国"/>
    <entry key="province" value="湖南省"/>
    <entry key="city" value="长沙市"/>
  </map>
</property>
```

- 注入 `Properties` 对象

```xml
<property name="properties">
  <props>
    <prop key="country">中国</prop>
    <prop key="province">湖南省</prop>
    <prop key="city">长沙市</prop>
  </props>
</property>
```

> **说明**：`property` 标签表示 `setter` 方式注入，构造器注入 `constructor-arg` 标签内部也可以写 `<array>`，`<list>`，`<set>`，`<map>`，`<props>` 标签

## 14. 第三方资源配置管理

- 导入 druid 坐标

```xml
<dependency>
  <groupId>com.alibaba</groupId>
  <artifactId>druid</artifactId>
  <version>1.2.28</version>
</dependency>
```

- 配置数据源对象作为 Spring 管理的 bean

```xml
<bean class="com.alibaba.druid.pool.DruidDataSource" id="dataSource">
  <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
  <property name="url" value="jdbc:mysql://127.0.0.1:3306/db"/>
  <property name="username" value="root"/>
  <property name="password" value="root"/>
</bean>
```

> **说明**：上述为直接写死连接信息的简化写法；`spring-09` 模块随后的实际配置改为通过 `${jdbc.driver}` 等占位符从 properties 文件读取，详见第 15 章

## 15. 加载 properties 文件

- 开启 context 命名空间

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd http://www.springframework.org/schema/context http://www.springframework.org/schema/context/spring-context.xsd">
</beans>
```

- 使用 context 命名空间，加载指定 properties 文件

```xml
<context:property-placeholder location="jdbc.properties"/>
```

- 使用 `${key}` 读取加载的属性值

```xml
<property name="username" value="${jdbc.username}"/>
```

- 不加载系统属性

```xml
<context:property-placeholder location="jdbc.properties" system-properties-mode="NEVER"/>
```

- 加载多个 properties 文件

```xml
<context:property-placeholder location="jdbc.properties, db.properties"/>
```

- 加载所有 properties 文件

```xml
<context:property-placeholder location="*.properties"/>
```

- 加载 properties 文件标准格式

```xml
<context:property-placeholder location="classpath:*.properties"/>
```

- 从类路径或 jar 包中搜索并加载 properties 文件

```xml
<context:property-placeholder location="classpath*:*.properties"/>
```

> **说明**：以上为 XML 配置方式（`spring-09`）；纯注解开发可通过 `@PropertySource` 加载 properties 文件（`spring-13`），详见第 20.1 节

## 16. 容器

### 16.1 创建容器

- 方式一：类路径加载配置文件（推荐）

```java
ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
```

- 方式二：文件系统路径加载配置文件

```java
ApplicationContext ctx = new FileSystemXmlApplicationContext("src/main/resources/applicationContext.xml");
```

- 方式三：加载多个配置文件

```java
ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml", "bean.xml");
```

- 方式四：通过底层 `BeanFactory` 加载配置文件（不常用）

```java
DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(factory);
reader.loadBeanDefinitions(new ClassPathResource("applicationContext.xml"));
```

> **说明**：`spring-10` 模块实际演示了方式一与 `getBean` 三种方式，方式二/三/四属于了解性扩展内容

### 16.2 获取 bean

- 方式一：根据 bean 名称（`id`）获取 bean 对象

```java
BookDao bookDao = (BookDao) ctx.getBean("bookDao");
```

- 方式二：根据 `bean 类型` 获取 bean 对象

```java
BookDao bookDao = ctx.getBean(BookDao.class);
```

- 方式三：根据 bean 名称（`id`）和类型获取 bean 对象（推荐）

```java
BookDao bookDao = ctx.getBean("bookDao", BookDao.class);
```

## 17. 注解开发

- 使用 `@Component` 定义 bean

```java
@Component("bookDao")
public class BookDaoImpl implements BookDao {
}

@Component
public class BookServiceImpl implements BookService {
}
```

- 核心配置文件中通过组件扫描加载 bean

```xml
<context:component-scan base-package="org.example.dao, org.example.service"/>
```

- Spring 提供 `@Component` 注解的三个衍生注解
  - `@Controller`：用于表现层 bean 定义
  - `@Service`：用于业务层 bean 定义
  - `@Repository`：用于数据层 bean 定义

```java
@Repository("bookDao")
public class BookDaoImpl implements BookDao {
}

@Service
public class BookServiceImpl implements BookService {
}
```

## 18. 纯注解开发（重点）

- `Spring 3.0` 开启了纯注解开发模式，使用 Java 类替代配置文件，开启了 Spring 快速开发模式
- 定义配置类，替代 XML 配置文件

```xml
<context:component-scan base-package="org.example"/>
```

```java
@Configuration
@ComponentScan("org.example")
public class SpringConfig {
}
```

- `@Configuration`：用于定义配置类，替代 XML 配置文件
- `@ComponentScan`：用于组件（`@Service`，`@Controller` 等）扫描，替代 XML 配置文件中的组件扫描配置，多个数据使用数组格式

```java
@ComponentScan({"org.example.service", "org.example.dao"})
```

- 读取 Spring 核心配置文件初始化容器对象切换为读取 Java 配置类初始化容器对象

```java
// 加载配置文件初始化容器
ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

// 加载配置类初始化容器
ApplicationContext ctx = new AnnotationConfigApplicationContext(SpringConfig.class);
```

## 19. bean 管理

### 19.1 bean 作用范围

- `@Scope`：用于定义 bean 的作用范围

```java
@Repository
@Scope("singleton")
public class BookDaoImpl implements BookDao {
}
```

### 19.2 bean 生命周期

- `@PostConstruct`：用于定义 bean 初始化方法
- `@PreDestroy`：用于定义 bean 销毁方法

```java
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
@Scope("singleton")
public class BookDaoImpl implements BookDao {
  // @PostConstruct 用于指定初始化方法
  @PostConstruct
  public void init() {
    System.out.println("book dao init ...");
  }

  // @PreDestroy 用于指定销毁方法
  @PreDestroy
  public void destroy() {
    System.out.println("book dao destroy ...");
  }
}
```

> **注意**：Spring 6+ 基于 Jakarta EE 9+，`@PostConstruct` 与 `@PreDestroy` 位于 `jakarta.annotation` 包（需导入 `jakarta.annotation-api` 坐标），而非旧的 `javax.annotation`

## 20. 依赖注入

### 20.1 自动装配

- 使用 `@Autowired` 注解开启自动装配模式（按类型）

```java
@Service
public class BookServiceImpl implements BookService {
  // @Autowired: 注入引用类型, 自动装配模式, 默认按类型装配
  @Autowired
  private BookDao bookDao;

  public void save() {
    System.out.println("book service save ...");
    bookDao.save();
  }
}
```

- 如果存在多个相同类型的 bean，可以使用 `@Qualifier` 注解指定 `bean id` 进行装配

```java
@Service
public class BookServiceImpl implements BookService {
  @Autowired
  // @Qualifier: 自动装配 bean 时按 bean 名称装配
  @Qualifier("bookDao")
  private BookDao bookDao;
}
```

> **注意**：在注入点上，`@Qualifier` 本身不会触发依赖注入，必须配合注入机制使用（如 `@Autowired`，`@Inject`，或单构造器的隐式注入）；此外，`@Qualifier` 也可单独标注在 `@Bean` 或 `@Component` 上用于声明限定符

- 使用 `@Value` 实现简单类型注入

```java
@Repository("bookDao")
public class BookDaoImpl implements BookDao {
  // @Value: 注入简单类型 (无需提供 set 方法)
  @Value("${name}")
  private String name;

  public void save() {
    System.out.println("book dao save ... " + name);
  }
}
```

- 使用 `@PropertySource` 加载 properties 文件

```java
@Configuration
@ComponentScan("org.example")
@PropertySource("classpath:jdbc.properties")
public class SpringConfig {
}
```

> **注意**：多文件请使用数组格式配置（也支持重复标注多个 `@PropertySource`）；早期版本不支持通配符，Spring 6.1+ 已支持通配符模式（如 `classpath*:*.properties`）

### 20.2 `@Autowired` 标注

- 字段（不推荐）

```java
@Service
public class BookServiceImpl implements BookService {
  @Autowired
  private BookDao bookDao;
}
```

> **说明**：生产代码不推荐使用字段注入（无法声明 `final` 不可变字段，不利于单元测试，且容易掩盖过多依赖或循环依赖问题），通常仅见于简单 Demo 或测试类中

- Setter 方法

```java
@Service
public class BookServiceImpl implements BookService {
  private BookDao bookDao;

  @Autowired
  public void setBookDao(BookDao bookDao) {
    this.bookDao = bookDao;
  }
}
```

> **使用场景**：需要在注入依赖后执行额外逻辑（比如参数校验、初始化操作）

- 构造方法（推荐）

```java
@Service
public class BookServiceImpl implements BookService {
  private BookDao bookDao;

  @Autowired
  public BookServiceImpl(BookDao bookDao) {
    this.bookDao = bookDao;
  }
}
```

> **使用场景**：
> - 强制依赖（确保注入的 Bean 必须存在，否则类无法实例化）
> - 推荐用于不可变对象（final 字段）
> - `Spring 4.3` 后，若类只有一个构造方法，可省略 `@Autowired`，Spring 会自动注入

## 21. 第三方 bean 管理

### 21.1 使用 `@Bean` 配置第三方 bean

```java
@Configuration
public class SpringConfig {
  // @Bean: 表示当前方法的返回值是一个 bean 对象, 添加到 IoC 容器中
  @Bean
  public DataSource dataSource() {
    DruidDataSource ds = new DruidDataSource();
    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
    ds.setUrl("jdbc:mysql://127.0.0.1:3306/db");
    ds.setUsername("root");
    ds.setPassword("root");

    return ds;
  }
}
```

### 21.2 使用独立的配置类管理第三方 bean

**方式一**

- 导入式（通过 `@Import` 导入的配置类可以不加 `@Configuration`）

```java
public class JdbcConfig {
  @Bean
  public DataSource dataSource() {
    DruidDataSource ds = new DruidDataSource();

    // 相关配置 (同 21.1)

    return ds;
  }
}
```

- 使用 `@Import` 注解手动加入配置类到核心配置，此注解只能添加一次，多个数据请用数组格式

```java
@Configuration
@ComponentScan("org.example")
@Import({JdbcConfig.class})
public class SpringConfig {
}
```

**方式二**

- 扫描式（被扫描的配置类必须标注 `@Configuration` 或 `@Component`）

```java
@Configuration
public class JdbcConfig {
  @Bean
  public DataSource dataSource() {
    DruidDataSource ds = new DruidDataSource();

    // 相关配置

    return ds;
  }
}
```

- 使用 `@ComponentScan` 注解扫描 `org.example.config` 与 `org.example.dao` 两个包，加载对应的配置类与组件

```java
@Configuration
@ComponentScan({"org.example.config", "org.example.dao"})
public class SpringConfig {
}
```

## 22. 第三方 bean 依赖注入

- 简单类型依赖注入

```java
public class JdbcConfig {
  @Value("com.mysql.cj.jdbc.Driver")
  private String driver;
  @Value("jdbc:mysql://127.0.0.1:3306/db")
  private String url;
  @Value("root")
  private String userName;
  @Value("root")
  private String password;

  @Bean
  public DataSource dataSource() {
    DruidDataSource ds = new DruidDataSource();
    ds.setDriverClassName(driver);
    ds.setUrl(url);
    ds.setUsername(userName);
    ds.setPassword(password);

    return ds;
  }
}
```

- 引用类型依赖注入

```java
@Bean
public DataSource dataSource(BookDao bookDao) {
  bookDao.save();

  DruidDataSource ds = new DruidDataSource();

  // 属性设置

  return ds;
}
```

- 引用类型注入只需要为 bean 定义方法设置形参即可，容器会根据类型自动装配对象

## 23. 整合 MyBatis

- 整合 MyBatis 的核心是配置 `SqlSessionFactoryBean`，并通过 `MapperScannerConfigurer`（底层扩展类）或 `@MapperScan` / `@Mapper` 注解扫描并注册 Mapper 接口（具体区别见下方对比表）

- 整合配置：定义 `MybatisConfig` 配置类，通过 `@Bean` 创建 `SqlSessionFactoryBean` 与 `MapperScannerConfigurer`（对应模块 `spring-15-spring-mybatis`）

```java
public class MybatisConfig {
  // SqlSessionFactoryBean 用于产生 SqlSessionFactory 对象
  @Bean
  public SqlSessionFactoryBean sqlSessionFactory(DataSource dataSource) {
    SqlSessionFactoryBean ssfb = new SqlSessionFactoryBean();
    ssfb.setTypeAliasesPackage("org.example.domain");
    ssfb.setDataSource(dataSource);
    return ssfb;
  }

  // MapperScannerConfigurer 用于扫描 Mapper 接口, 注意该方法需定义为 static
  @Bean
  public static MapperScannerConfigurer mapperScannerConfigurer() {
    MapperScannerConfigurer msc = new MapperScannerConfigurer();
    msc.setBasePackage("org.example.dao");
    return msc;
  }
}
```

- 在核心配置类中通过 `@Import` 导入 `JdbcConfig` 与 `MybatisConfig`

```java
@Configuration
@ComponentScan("org.example")
@PropertySource("classpath:jdbc.properties")
@Import({JdbcConfig.class, MybatisConfig.class})
public class SpringConfig {
}
```

> **说明**：`spring-15` 在 `MybatisConfig` 中通过 `MapperScannerConfigurer` 扫描 Mapper；后续模块（`spring-16` / `spring-20` / `spring-23` / `spring-24`）改用 `SpringConfig` 上的 `@MapperScan("org.example.dao")`，并从 `MybatisConfig` 中移除了 `MapperScannerConfigurer`（二者选其一即可，勿重复配置）

**`@ComponentScan` 与 `@MapperScan` / `@Mapper` 对比**

| 特性 | `@ComponentScan` | `@MapperScan` / `@Mapper` |
| --- | --- | --- |
| 归属框架 | Spring Framework | `@MapperScan` 归属 **MyBatis-Spring**，`@Mapper` 归属 **MyBatis 核心库** |
| 扫描目标 | **类**（`@Service`，`@Controller`） | **接口**（Mapper Interface） |
| 处理方式 | 直接实例化类 | 使用 JDK 动态代理生成实现类 |
| 能否扫描 DAO | **不能**（无法处理接口代理） | **能**（专为 DAO 设计） |
| 典型用法 | 自动扫描业务逻辑层 | 自动扫描数据访问层 |

如果 DAO 层 **不是** MyBatis 的 Mapper 接口：

- JPA Repository：Spring Data JPA 的接口可以使用 `@Repository`（虽然通常也是通过 `@EnableJpaRepositories` 注解扫描）
- 普通的实现类：如果你写了一个 `UserDaoImpl` 类并实现了 `UserDao` 接口，且在这个类上加了 `@Repository`，那么 `@ComponentScan` 可以扫描到这个 `UserDaoImpl`

> **注意**：不要使用 `@ComponentScan` 来管理 MyBatis 的 Mapper 接口

**`@Mapper` 与 `@MapperScan` 对比**

| 特性 | `@Mapper` | `@MapperScan` |
| --- | --- | --- |
| 作用目标 | 单个 Mapper 接口 | 启动类或配置类 |
| 扫描方式 | 需配合 Spring Boot（`mybatis-spring-boot-starter`）自动扫描；纯 Spring 中仍需 `@MapperScan` 或 `MapperScannerConfigurer` | 指定包路径进行批量扫描 |
| 适用场景 | Mapper 接口数量较少或位置分散 | Mapper 接口集中管理，希望简化配置 |

> **注意**：
> - 在旧版 IDEA 中，单独使用 `@Mapper` 时在 Service 层通过 `@Autowired` 注入 Mapper 接口，可能会提示 `Could not autowire. No beans of 'UserMapper' type found` 的警告
> - 原因：`@Mapper` 是 MyBatis 的注解，旧版 IDEA 的 Spring 插件无法完全识别它，因此会误判为找不到 Bean

**总结**

- Mapper 接口由 `@MapperScan` 或 `MapperScannerConfigurer` 扫描并通过动态代理注册，**无需（也不建议）额外添加 `@Repository` 注解**（与本项目 `AccountDao`，`LogDao` 源码一致）
- 现代 IDEA 对 `@Mapper` 与 `@MapperScan` 已支持良好；如使用旧版 IDEA 出现注入误报，可调整 IDEA 检查级别或视情况再补充注解

## 24. 整合 JUnit

- 导入 `spring-test` 与 `junit-jupiter` 坐标（版本由父 `pom.xml` 的 `<dependencyManagement>` 统一管理，分别为 `7.0.12` 和 `6.1.3`）

```xml
<dependency>
  <groupId>org.junit.jupiter</groupId>
  <artifactId>junit-jupiter</artifactId>
  <scope>test</scope>
</dependency>

<dependency>
  <groupId>org.springframework</groupId>
  <artifactId>spring-test</artifactId>
  <scope>test</scope>
</dependency>
```

- 名称：`@ExtendWith`，`@ContextConfiguration`
- 类型：类注解
- 位置：测试类定义上方
- 作用：设置 JUnit 运行时由 Spring 扩展接管，并加载指定配置类初始化容器，测试类中可直接注入 bean

```java
// 注册 Spring 测试扩展
@ExtendWith(SpringExtension.class)
// 指定配置类
@ContextConfiguration(classes = SpringConfig.class)
public class AccountServiceTest {
  // 自动装配注入 bean
  @Autowired
  private AccountService accountService;

  @Test
  public void testSave() {
    Account account = new Account();
    account.setName("测试用户");
    account.setMoney(new BigDecimal("1000.00"));

    int result = accountService.save(account);
    System.out.println("保存结果 (受影响行数): " + result);
    System.out.println("保存" + (result > 0 ? "成功" : "失败"));
    assertTrue(result > 0);
  }

  @Test
  public void testSelectAll() {
    List<Account> accounts = accountService.selectAll();
    System.out.println("查询所有账户结果: " + accounts);
    System.out.println("总共查询到 " + accounts.size() + " 条记录");
    assertNotNull(accounts);
  }
}
```

**说明**

- JUnit 5+（JUnit Jupiter）使用 `@ExtendWith(SpringExtension.class)` 替代 JUnit 4 的 `@RunWith(SpringJUnit4ClassRunner.class)`
- 加载 XML 配置文件可使用 `@ContextConfiguration(locations = "classpath:applicationContext.xml")`
- 测试类中通过 `@Autowired` 注入的 bean 与正式环境一致，测试完毕无需手动关闭容器

## 25. AOP 简介

AOP（Aspect Oriented Programming）：面向切面编程，是一种编程范式，用于将横切关注点（如日志记录，性能监控等）从业务逻辑中分离出来，以提高代码的可维护性和可扩展性

- 连接点（Join Point）：程序执行过程中明确的点，如方法调用，异常抛出等
- 切入点（Pointcut）：匹配连接点的表达式，用于定义哪些连接点需要被拦截
- 通知（Advice）：在切入点匹配的连接点上执行的动作，包括前置，后置，环绕通知等
- 切面（Aspect）：关注点的模块化（通常是一个类），是切入点和通知的结合

## 26. AOP 入门案例

- 导入 AOP 相关坐标

```xml
<dependency>
  <groupId>org.aspectj</groupId>
  <artifactId>aspectjweaver</artifactId>
  <version>1.9.27</version>
</dependency>
```

- 定义 dao 接口与实现类

```java
public interface BookDao {
  void save();
}
```

```java
@Repository
public class BookDaoImpl implements BookDao {
  @Override
  public void save() {
    System.out.println("book dao save ...");
  }
}
```

- 定义通知类，制作通知

```java
public class MyAdvice {
  public void beforeSave() {
    System.out.println("执行时间: " + System.currentTimeMillis());
  }
}
```

- 定义切入点

```java
public class MyAdvice {
  @Pointcut("execution(void org.example.dao.BookDao.save())")
  private void savePointcut() {}
}
```

> **注意**：切入点定义依托一个不具有实际意义的方法进行，即无参数，无返回值，方法体无实际逻辑

- 绑定切入点与通知关系，并指定通知添加到原始连接点的具体执行位置

```java
public class MyAdvice {
  @Pointcut("execution(void org.example.dao.BookDao.save())")
  private void savePointcut() {}

  @Before("savePointcut()")
  public void beforeSave() {
    System.out.println("执行时间: " + System.currentTimeMillis());
  }
}
```

- 定义通知类受 Spring 容器管理，并定义当前类为切面类

```java
@Component
@Aspect
public class MyAdvice {
  @Pointcut("execution(void org.example.dao.BookDao.save())")
  private void savePointcut() {}

  @Before("savePointcut()")
  public void beforeSave() {
    System.out.println("执行时间: " + System.currentTimeMillis());
  }
}
```

- 开启 Spring 对 AOP 注解驱动支持

```java
@Configuration
@ComponentScan("org.example")
@EnableAspectJAutoProxy
public class SpringConfig {
}
```

## 27. AOP 工作流程

1. Spring 容器启动
2. 读取所有切面配置中的切入点
3. 初始化 bean，判定 bean 对应的类中的方法是否匹配到任意切入点
   - 匹配失败，创建对象
   - 匹配成功，创建原始对象（`目标对象`）的 `代理` 对象
4. 获取 bean 执行方法
   - 获取 bean，调用方法并执行，完成操作
   - 获取的 bean 是代理对象时，根据代理对象的运行模式运行原始方法与增强的内容，完成操作

## 28. AOP 核心概念

除第 25 节介绍的连接点，切入点，通知与切面外，结合 AOP 工作流程还涉及以下两个核心概念：

- 目标对象（Target）：原始功能去掉共性功能对应的类产生的对象，这种对象是无法直接完成最终工作的
- 代理（Proxy）：目标对象无法直接完成工作，需要对其进行功能回填，通过原始对象的代理对象实现

## 29. AOP 切入点表达式

- 切入点表达式：用于描述切入点（见第 25 节）匹配规则的语法表达式

```java
package org.example.dao;

public interface BookDao {
  void save();
}
```

```java
public class BookDaoImpl implements BookDao {
  @Override
  public void save() {
    System.out.println("book dao save ...");
  }
}
```

- 描述方式一：执行 `org.example.dao` 包下的 BookDao 接口中的无参数 save 方法
  - `execution(void org.example.dao.BookDao.save())`
- 描述方式二：执行 `org.example.dao.impl` 包下的 BookDaoImpl 类中的无参数 save 方法
  - `execution(void org.example.dao.impl.BookDaoImpl.save())`

**说明**

- 切入点表达式标准格式：`execution([修饰符] 返回值类型 [包名.类名.]方法名(参数列表) [throws 异常类型])`
  - `execution(void org.example.dao.impl.BookDaoImpl.save())`

> **注意**：方括号 `[]` 表示可选部分，星号 `*` 是通配符，加号 `+` 专用于匹配子类类型

**常见示例**

| 表达式 | 含义 |
| --- | --- |
| `execution(* *(..))` | 匹配 **所有** 方法 |
| `execution(public * *(..))` | 匹配所有 **public** 修饰的方法 |
| `execution(* org.example.dao.*.*(..))` | 匹配 `org.example.dao` 包下任意类的任意方法 |
| `execution(* org.example.dao..*.*(..))` | 匹配 `org.example.dao` 包 **及其子包** 下任意类的任意方法 |
| `execution(* save*(..))` | 匹配所有以 `save` 开头的方法 |
| `execution(* *..*Service.*(..))` | 匹配任意包下以 `Service` 结尾的类的任意方法 |
| `execution(* *..*BookDao+.*(..))` | 匹配任意包下以 `BookDao` 结尾的类/接口 **及其子类/实现类** 的任意方法（`spring-18` 使用） |
| `bean(bookDao)` | 匹配名为 `bookDao` 的 bean 的所有方法（非 execution，属 bean 切入点指示器） |

## 30. AOP 通知类型

- AOP 通知描述了抽取的共性功能，根据共性功能抽取的位置不同，最终运行代码时要将其加入到合理的位置
- 以下范例使用的切入点均为 `spring-19` 模块中定义的 `selectPointcut()`，匹配 `BookDao.select()` 方法

```java
@Pointcut("execution(int org.example.dao.BookDao.select())")
private void selectPointcut() {}
```

### 30.1 前置通知

- `@Before`：目标方法 **执行前**
- 范例：

```java
@Before("selectPointcut()")
public void before() {
  System.out.println("before advice ...");
}
```

### 30.2 后置返回通知

- `@AfterReturning`：目标方法 **正常执行完成后**（无异常）
- 范例：

```java
@AfterReturning("selectPointcut()")
public void afterReturning() {
  System.out.println("after returning advice ...");
}
```

### 30.3 环绕通知（重点）

- `@Around`：目标方法 **执行前后**（可完全控制目标方法）
- 范例：

```java
@Around("selectPointcut()")
public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
  System.out.println("around before advice ...");
  // 调用原始目标方法, 获取返回值
  Object result = joinPoint.proceed();
  System.out.println("around after advice ...");

  return result;
}
```

> **注意**：环绕通知必须要手动调用 `joinPoint.proceed()` 方法，否则目标方法将不会执行

### 30.4 后置异常通知

- `@AfterThrowing`：目标方法 **抛出异常后**
- 范例：

```java
@AfterThrowing("selectPointcut()")
public void afterThrowing() {
  System.out.println("after throwing advice ...");
}
```

### 30.5 最终通知

- `@After`：目标方法 **执行完毕后**（无论是否抛异常）
- 范例：

```java
@After("selectPointcut()")
public void after() {
  System.out.println("after advice ...");
}
```

## 31. AOP 案例：接口执行效率

- 需求：对业务层的所有方法进行性能测试，统计万次执行耗时

- 定义切入点，匹配业务层接口的所有方法

```java
// 匹配业务层的所有方法
// execution 表达式: * org.example.service.AccountService.*(..)
//  - 第一个 *: 匹配任意返回值类型
//  - AccountService.*: 匹配 AccountService 接口的所有方法
//  - (..): 匹配任意参数列表
@Pointcut("execution(* org.example.service.AccountService.*(..))")
private void servicePointcut() {}
```

- 使用环绕通知执行万次性能测试

```java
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
```

**说明**

- 业务层代码无需任何改动，增强逻辑通过代理对象自动织入
- 该案例基于整合 MyBatis 的环境，调用 `accountService.selectAll()` 即可触发测试

## 32. AOP 通知获取数据

- 获取切入点方法的参数
  - `JoinPoint`：适用于前置，后置，最终，异常通知
  - `ProceedingJoinPoint`：适用于环绕通知
- 获取切入点方法的返回值
  - 后置返回通知（`@AfterReturning`）：可以获取目标方法的返回值
  - 环绕通知（`@Around`）：可以获取目标方法的返回值，并可以对其进行修改
- 获取切入点方法运行时的异常信息
  - 后置异常通知（`@AfterThrowing`）：可以获取目标方法抛出的异常信息
  - 环绕通知（`@Around`）：可以获取目标方法抛出的异常信息，并可以对其进行处理

```java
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
```

## 33. AOP 案例：密码处理

- 需求：对传入业务层的字符串参数自动去除首尾空格，保证数据干净

- 定义切入点，匹配业务层中返回 boolean 且带两个参数的方法

```java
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
}
```

- 使用环绕通知对字符串参数进行 trim 处理，再用处理后的参数调用目标方法

```java
// 位于同一个切面类 MyAdvice 内部 (此处 MyAdvice.serviceMethodPointcut() 为同类引用, 跨类引用时切入点需改为 public)
@Component
@Aspect
public class MyAdvice {
  // ... serviceMethodPointcut() 定义见上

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
```

**说明**

- `pjp.proceed(args)`：使用修改后的参数列表调用原始方法，参数未修改时可直接 `pjp.proceed()`
- 执行 `AppForHandlePassword`，密码 `"  root  "` 会被自动 trim 后再传给数据层，无需修改任何业务代码

## 34. 通知执行顺序（重点）

- **目标方法正常执行**：环绕前置 → 前置通知 → 目标方法 → 后置返回通知 → 最终通知 → 环绕后置
- **目标方法抛出异常**：环绕前置 → 前置通知 → 目标方法抛异常 → 后置异常通知 → 最终通知 → 环绕异常处理

> **说明**：以上为 Spring 5.2.7+ 同一切面内各通知的默认执行顺序

## 35. Spring 事务简介

- 事务作用：在数据层保障一系列的数据库操作同成功同失败
- Spring 事务作用：在数据层或 `业务层` 保障一系列的数据库操作同成功同失败

```java
public interface PlatformTransactionManager {
  // 开启事务, 返回事务状态对象
  TransactionStatus getTransaction(TransactionDefinition definition) throws TransactionException;
  void commit(TransactionStatus status) throws TransactionException;
  void rollback(TransactionStatus status) throws TransactionException;
}

// DataSourceTransactionManager 继承 AbstractPlatformTransactionManager, 用于管理 JDBC 事务
public class DataSourceTransactionManager extends AbstractPlatformTransactionManager {
}
```

**模拟银行转账场景**

- 在业务层实现类方法上添加 Spring 事务管理

```java
public class AccountServiceImpl implements AccountService {
  @Transactional(rollbackFor = Exception.class)
  public void transfer(String out, String in, BigDecimal money) {
    accountDao.outMoney(out, money);
    accountDao.inMoney(in, money);
  }
}
```

> **注意**：
> - Spring 注解式事务通常添加在业务层 **实现类**（或实现类方法）上，而不是接口上
> - 纯 Spring Framework 默认有接口走 JDK 动态代理，无接口走 CGLIB 代理；Spring Boot 2.0+ 才默认启用 CGLIB 代理。由于 Java 接口注解不会被实现类继承，在类代理（CGLIB）或 AspectJ 模式下接口上的 `@Transactional` 可能无法生效，因此官方推荐标注在实现类（表示当前类所有公有方法开启事务）或实现类方法（表示当前方法开启事务）上
> - `spring-23` 模块的完整实现（`AccountServiceImpl#transfer`）在此基础上还包含参数校验与受影响行数检查等健壮性处理

- 设置事务管理器

```java
@Bean
public PlatformTransactionManager transactionManager(DataSource dataSource) {
  DataSourceTransactionManager ptm = new DataSourceTransactionManager();
  ptm.setDataSource(dataSource);
  return ptm;
}
```

> **注意**：事务管理器要根据实现技术进行选择，MyBatis 框架使用的是 JDBC 事务

- 开启注解式事务驱动

```java
@Configuration
@ComponentScan("org.example")
@MapperScan("org.example.dao")
@PropertySource("classpath:jdbc.properties")
@Import({JdbcConfig.class, MybatisConfig.class})
@EnableTransactionManagement
public class SpringConfig {
}
```

> **说明**：此处通过 `@MapperScan` 扫描 Mapper 接口，对应的 `MybatisConfig` 仅保留 `sqlSessionFactory` 即可（不再重复定义 `MapperScannerConfigurer`）

## 36. Spring 事务角色

### 36.1 事务管理员

- 事务管理员：负责开启、提交、回滚事务
- 通常是业务层方法，调用数据层方法时会自动加入事务

```java
@Transactional(rollbackFor = Exception.class)
public void transfer(String out, String in, BigDecimal money) {
  accountDao.outMoney(out, money);
  accountDao.inMoney(in, money);
}
```

### 36.2 事务协调员

- 事务协调员：负责协调事务管理员开启的事务
- 通常是数据层方法，被事务管理员调用

## 37. 事务配置

### 37.1 事务相关配置

| 属性 | 作用 | 默认值 |
| --- | --- | --- |
| `propagation` | 事务传播行为 | `REQUIRED` |
| `isolation` | 事务隔离级别 | `DEFAULT` |
| `timeout` | 事务超时时间 | `-1`：使用底层事务系统的默认超时时间（无默认超时则不超时） |
| `readOnly` | 是否只读事务 | `false` |
| `rollbackFor` | 触发回滚的异常类型 | `RuntimeException`，`Error` |
| `noRollbackFor` | 不触发回滚的异常类型 | 无 |

### 37.2 事务传播行为

- 事务传播行为：定义了事务管理员开启的事务如何被事务协调员加入
- 常用值：
  - `REQUIRED`（默认）：如果当前没有事务，则创建新事务；如果当前有事务，则加入该事务
  - `SUPPORTS`：如果当前没有事务，则以非事务方式执行；如果当前有事务，则加入该事务
  - `MANDATORY`：如果当前没有事务，则抛出异常；如果当前有事务，则加入该事务
  - `REQUIRES_NEW`：无论当前是否有事务，都创建新事务，并将当前事务挂起
  - `NOT_SUPPORTED`：以非事务方式执行，如果当前存在事务，则将当前事务挂起
  - `NEVER`：如果当前没有事务，则以非事务方式执行；如果当前有事务，则抛出异常
  - `NESTED`：如果当前没有事务，则创建新事务；如果当前有事务，则创建嵌套事务（通过 savepoint 实现，不挂起当前事务）

- 在业务层方法上添加 Spring 事务，设置事务传播行为 `REQUIRES_NEW`

```java
@Service
public class LogServiceImpl implements LogService {
  private LogDao logDao;

  @Autowired
  public void setLogDao(LogDao logDao) {
    this.logDao = logDao;
  }

  /**
   * 记录转账日志
   * 使用 REQUIRES_NEW 传播级别, 创建独立的新事务, 确保日志事务与转账事务互不影响
   *
   * @param out    转出账户
   * @param in     转入账户
   * @param money  转账金额
   * @param status 转账状态: true-成功, false-失败
   */
  @Override
  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void log(String out, String in, BigDecimal money, boolean status) {
    try {
      // 参数校验
      if (out == null || in == null || money == null) {
        throw new IllegalArgumentException("日志参数不能为空");
      }

      // 格式化时间戳
      String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

      // 构建日志信息, 包含转账状态
      String statusText = status ? "成功" : "失败";
      String logInfo = String.format("[%s] 转账%s: 从账户 %s 转入账户 %s, 金额: %.2f",
        currentTime, statusText, out, in, money);

      // 记录日志
      logDao.log(logInfo);
    } catch (Exception e) {
      // 日志记录失败时, 打印到控制台, 但不影响主业务
      System.err.println("转账日志记录失败: " + e.getMessage());
    }
  }
}
```

> **注意**：在 `@Transactional` 方法内部捕获并吞掉 `Exception` 会导致 Spring 事务代理无法感知异常，从而不会触发当前日志事务回滚。若希望日志失败时回滚日志事务且不影响外层转账事务，应交由调用方捕获异常，或在 `catch` 块中显式调用 `TransactionAspectSupport.currentTransactionStatus().setRollbackOnly()` 标记回滚

**调用方**：转账业务根据执行结果调用日志方法，由于日志使用 `REQUIRES_NEW`，日志事务与转账事务相互独立

```java
@Service
public class AccountServiceImpl implements AccountService {
  private AccountDao accountDao;
  private LogService logService;

  @Autowired
  public void setAccountDao(AccountDao accountDao) {
    this.accountDao = accountDao;
  }

  @Autowired
  public void setLogService(LogService logService) {
    this.logService = logService;
  }

  @Transactional(rollbackFor = Exception.class)
  public void transfer(String out, String in, BigDecimal money) {
    try {
      // 转账操作 (参数校验与 DAO 调用略)
      // ...

      // 转账成功, 记录成功日志 (独立事务, 不受转账事务影响)
      logService.log(out, in, money, true);
    } catch (Exception e) {
      // 转账失败, 记录失败日志 (独立事务, 不受转账事务回滚影响)
      logService.log(out, in, money, false);

      // 重新抛出异常, 触发转账事务回滚
      throw e;
    }
  }
}
```
