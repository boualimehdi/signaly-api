package com.signaly.signalyapi.restapi.mapper;

import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.restapi.dto.input.AccountInput;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class AccountInputMapper {

    public static Account toModel(AccountInput input) {
        return Account.builder()
                .fullName(input.fullName())
                .email(input.email())
                .active(input.active())
                .build();
    }
}
