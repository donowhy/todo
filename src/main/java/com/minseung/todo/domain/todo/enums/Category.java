package com.minseung.todo.domain.todo.enums;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum Category {
    TASK("할 일"),
    APPOINTMENT("약속")
    ;

    private final String name;
}
