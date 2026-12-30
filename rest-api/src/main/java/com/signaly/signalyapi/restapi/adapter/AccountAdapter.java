package com.signaly.signalyapi.restapi.adapter;

import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.core.service.AccountService;
import com.signaly.signalyapi.restapi.dto.input.AccountInput;
import com.signaly.signalyapi.restapi.dto.response.AccountResponse;
import com.signaly.signalyapi.restapi.mapper.AccountInputMapper;
import com.signaly.signalyapi.restapi.mapper.AccountResponseMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class AccountAdapter {

    private final AccountService accountService;

    public AccountResponse create(AccountInput input) {
        log.debug("Mapping account input to model for creation");
        return AccountResponseMapper.toResponse(accountService.create(AccountInputMapper.toModel(input)));
    }

    public AccountResponse findById(Long id) {
        log.debug("Fetching account with id {} and mapping it to response", id);
        return AccountResponseMapper.toResponse(accountService.findById(id));
    }

    public List<AccountResponse> findAll() {
        log.debug("Fetching all accounts and mapping them to responses");
        return accountService.findAll().stream().map(AccountResponseMapper::toResponse).toList();
    }

    public AccountResponse update(Long id, AccountInput input) {
        log.debug("Mapping account input to model for update of id {}", id);
        Account account = AccountInputMapper.toModel(input);
        return AccountResponseMapper.toResponse(accountService.update(id, account));
    }

    public void deleteById(Long id) {
        log.debug("Delegating deletion of account with id {}", id);
        accountService.deleteById(id);
    }
}
