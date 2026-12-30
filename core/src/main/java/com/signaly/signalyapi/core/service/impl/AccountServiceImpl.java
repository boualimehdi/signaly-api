package com.signaly.signalyapi.core.service.impl;

import com.signaly.signalyapi.core.exception.ResourceNotFoundException;
import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.core.provider.AccountProvider;
import com.signaly.signalyapi.core.service.AccountService;
import jakarta.inject.Named;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Named
@Slf4j
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountProvider accountProvider;

    @Override
    public Account create(Account account) {
        log.debug("Creating account, active={}", account.isActive());
        Account created = accountProvider.create(account);
        log.info("Account created with id {}", created.getId());
        return created;
    }

    @Override
    public Account findById(Long id) {
        log.debug("Looking up account with id {}", id);
        return accountProvider.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id));
    }

    @Override
    public List<Account> findAll() {
        List<Account> accounts = accountProvider.findAll();
        log.debug("Found {} accounts", accounts.size());
        return accounts;
    }

    @Override
    public Account update(Long id, Account account) {
        log.debug("Updating account with id {}, active={}", id, account.isActive());
        Account updated = accountProvider.update(id, account);
        log.info("Account with id {} updated", id);
        return updated;
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Deleting account with id {}", id);
        accountProvider.deleteById(id);
        log.info("Account with id {} deleted", id);
    }
}
