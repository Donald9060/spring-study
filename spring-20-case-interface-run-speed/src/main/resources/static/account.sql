DROP TABLE IF EXISTS `account`;

CREATE TABLE `account` (
  `id`    INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  `name`  VARCHAR(20)                    COMMENT '姓名',
  `money` DECIMAL(10, 2)                 COMMENT '金额'
);

INSERT INTO `account` (`name`, `money`) VALUES ('张三', 1000),
                                               ('李四', 1000);
