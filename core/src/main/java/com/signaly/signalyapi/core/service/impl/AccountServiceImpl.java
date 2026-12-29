package com.signaly.signalyapi.core.service.impl;

import com.signaly.signalyapi.core.exception.ResourceNotFoundException;
import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.core.provider.AccountProvider;
import com.signaly.signalyapi.core.service.AccountService;
import jakarta.inject.Named;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Named
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountProvider accountProvider;

    @Override
    public Account create(Account account) {
        return accountProvider.create(account);
    }

    @Override
    public Account findById(Long id) {
        return accountProvider.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id));
    }

    @Override
    public List<Account> findAll() {
        return accountProvider.findAll();
    }

    @Override
    public Account update(Long id, Account account) {
        return accountProvider.update(id, account);
    }

    @Override
    public void deleteById(Long id) {
        accountProvider.deleteById(id);
    }
}
