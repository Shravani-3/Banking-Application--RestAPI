package com.hemant.banking_app.service;

import com.hemant.banking_app.dto.AccountDto;
import com.hemant.banking_app.entity.Account;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto deposit(Long id, double amount);
    AccountDto withdraw(Long id, double amount);
    List<AccountDto> getAllAccounts();
    public  void deleteAccount(Long id);
}
