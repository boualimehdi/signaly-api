package com.signaly.signalyapi.persistence.adapter;

import com.signaly.signalyapi.core.exception.ResourceNotFoundException;
import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.core.provider.AccountProvider;
import com.signaly.signalyapi.persistence.entity.AccountEntity;
import com.signaly.signalyapi.persistence.mapper.AccountMapper;
import com.signaly.signalyapi.persistence.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Slf4j
@RequiredArgsConstructor
public class AccountProviderAdapter implements AccountProvider {

    private final AccountRepository accountRepository;

    @Override
    public Account create(Account account) {
        log.debug("Saving new account entity");
        return AccountMapper.toModel(accountRepository.save(AccountMapper.toEntity(account)));
    }

    @Override
    public Optional<Account> findById(Long id) {
        log.debug("Querying account entity with id {}", id);
        return accountRepository.findById(id).map(AccountMapper::toModel);
    }

    @Override
    public List<Account> findAll() {
        log.debug("Querying all account entities");
        return accountRepository.findAll().stream().map(AccountMapper::toModel).toList();
    }

    @Override
    public Account update(Long id, Account account) {
        log.debug("Updating account entity with id {}", id);
        AccountEntity existing = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id));
        existing.setFullName(account.getFullName());
        existing.setEmail(account.getEmail());
        existing.setActive(account.isActive());
        return AccountMapper.toModel(accountRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Deleting account entity with id {}", id);
        if (!accountRepository.existsById(id)) {
            throw new ResourceNotFoundException("Account", id);
        }
        accountRepository.deleteById(id);
    }
}
