package com.signaly.signalyapi.core.service;

import com.signaly.signalyapi.core.model.Account;

import java.util.List;

public interface AccountService {

    Account create(Account account);

    Account findById(Long id);

    List<Account> findAll();

    Account update(Long id, Account account);

    void deleteById(Long id);
}
