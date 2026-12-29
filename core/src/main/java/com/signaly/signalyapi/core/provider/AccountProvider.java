package com.signaly.signalyapi.core.provider;

import com.signaly.signalyapi.core.model.Account;

import java.util.List;
import java.util.Optional;

public interface AccountProvider {

    Account create(Account account);

    Optional<Account> findById(Long id);

    List<Account> findAll();

    Account update(Long id, Account account);

    void deleteById(Long id);
}
