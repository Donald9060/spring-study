package org.example.dao;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

// Mapper 接口由 @MapperScan 注册, 无需 (也不建议) 添加 @Repository 注解
public interface AccountDao {
  @Update("update account set money = money + #{money} where name = #{name}")
  int inMoney(@Param("name") String name, @Param("money") BigDecimal money);

  // and money >= #{money}: 数据库层面保证余额充足, 防止扣成负数
  @Update("update account set money = money - #{money} where name = #{name} and money >= #{money}")
  int outMoney(@Param("name") String name, @Param("money") BigDecimal money);
}
