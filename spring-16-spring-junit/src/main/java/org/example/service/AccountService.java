package org.example.service;

import org.example.domain.Account;

import java.util.List;

public interface AccountService {
  int save(Account account);
  int delete(Integer id);
  int update(Account account);
  List<Account> selectAll();
  Account selectById(Integer id);
}
