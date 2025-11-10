package com.minseung.todo.domain.todo.enums;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum Goal {

    YEARLY("yearly"),
    MONTHLY("monthly"),
    DAY("day"),
    ;


    private final String name;
}
