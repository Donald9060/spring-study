package org.example.dao;

import org.apache.ibatis.annotations.Select;
import org.example.domain.Account;

import java.util.List;

// Mapper 接口由 MapperScannerConfigurer 注册, 无需 (也不建议) 添加 @Repository 注解
public interface AccountDao {
  @Select("select * from account")
  List<Account> selectAll();
}
