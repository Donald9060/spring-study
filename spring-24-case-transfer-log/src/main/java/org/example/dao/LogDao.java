package org.example.dao;

import org.apache.ibatis.annotations.Insert;

// Mapper 接口由 @MapperScan 注册, 无需 (也不建议) 添加 @Repository 注解
public interface LogDao {
  @Insert("insert into log(info) values(#{info})")
  int log(String info);
}
