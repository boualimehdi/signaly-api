package com.signaly.signalyapi.restapi.mapper;

import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.restapi.dto.response.AccountResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class AccountResponseMapper {

    public static AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getId(), account.getFullName(), account.getEmail(), account.isActive());
    }
}
