package com.signaly.signalyapi.restapi.controller;

import com.signaly.signalyapi.restapi.adapter.AccountAdapter;
import com.signaly.signalyapi.restapi.dto.input.AccountInput;
import com.signaly.signalyapi.restapi.dto.response.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountAdapter accountAdapter;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@RequestBody AccountInput input) {
        return accountAdapter.create(input);
    }

    @GetMapping("/{id}")
    public AccountResponse findById(@PathVariable Long id) {
        return accountAdapter.findById(id);
    }

    @GetMapping
    public List<AccountResponse> findAll() {
        return accountAdapter.findAll();
    }

    @PutMapping("/{id}")
    public AccountResponse update(@PathVariable Long id, @RequestBody AccountInput input) {
        return accountAdapter.update(id, input);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        accountAdapter.deleteById(id);
    }
}
