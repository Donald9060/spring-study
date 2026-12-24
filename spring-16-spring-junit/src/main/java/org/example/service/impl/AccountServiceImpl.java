package org.example.service.impl;

import org.example.dao.AccountDao;
import org.example.domain.Account;
import org.example.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
  private AccountDao accountDao;

  @Autowired
  public void setAccountDao(AccountDao accountDao) {
    this.accountDao = accountDao;
  }

  @Override
  public int save(Account account) {
    return accountDao.save(account);
  }

  @Override
  public int update(Account account) {
    return accountDao.update(account);
  }

  @Override
  public int delete(Integer id) {
    return accountDao.delete(id);
  }

  @Override
  public Account selectById(Integer id) {
    return accountDao.selectById(id);
  }

  @Override
  public List<Account> selectAll() {
    return accountDao.selectAll();
  }
}
