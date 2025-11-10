package com.minseung.todo.domain.todo.enums;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum Priority {

    High(""),
    MIDDLE(""),
    LOW(""),
    NONE(""),
    ;
    private final String name;
}
