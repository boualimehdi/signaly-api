package com.signaly.signalyapi.restapi.adapter;

import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.core.service.AccountService;
import com.signaly.signalyapi.restapi.dto.input.AccountInput;
import com.signaly.signalyapi.restapi.dto.response.AccountResponse;
import com.signaly.signalyapi.restapi.mapper.AccountInputMapper;
import com.signaly.signalyapi.restapi.mapper.AccountResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AccountAdapter {

    private final AccountService accountService;

    public AccountResponse create(AccountInput input) {
        return AccountResponseMapper.toResponse(accountService.create(AccountInputMapper.toModel(input)));
    }

    public AccountResponse findById(Long id) {
        return AccountResponseMapper.toResponse(accountService.findById(id));
    }

    public List<AccountResponse> findAll() {
        return accountService.findAll().stream().map(AccountResponseMapper::toResponse).toList();
    }

    public AccountResponse update(Long id, AccountInput input) {
        Account account = AccountInputMapper.toModel(input);
        return AccountResponseMapper.toResponse(accountService.update(id, account));
    }

    public void deleteById(Long id) {
        accountService.deleteById(id);
    }
}
