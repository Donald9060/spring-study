package org.example.dao;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.example.domain.Account;

import java.util.List;

// Mapper 接口由 @MapperScan 注册, 无需 (也不建议) 添加 @Repository 注解
public interface AccountDao {
  @Insert("insert into account(name, money) values (#{name}, #{money})")
  int save(Account account);

  @Delete("delete from account where id = #{id}")
  int delete(Integer id);

  @Update("update account set name = #{name}, money = #{money} where id = #{id}")
  int update(Account account);

  @Select("select * from account")
  List<Account> selectAll();

  @Select("select * from account where id = #{id}")
  Account selectById(Integer id);
}
