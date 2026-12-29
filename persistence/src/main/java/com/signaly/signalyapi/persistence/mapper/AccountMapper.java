package com.signaly.signalyapi.persistence.mapper;

import com.signaly.signalyapi.core.model.Account;
import com.signaly.signalyapi.persistence.entity.AccountEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class AccountMapper {

    public static Account toModel(AccountEntity entity) {
        return Account.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .active(entity.isActive())
                .build();
    }

    public static AccountEntity toEntity(Account account) {
        return AccountEntity.builder()
                .id(account.getId())
                .fullName(account.getFullName())
                .email(account.getEmail())
                .active(account.isActive())
                .build();
    }
}
