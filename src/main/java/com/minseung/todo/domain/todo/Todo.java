package com.minseung.todo.domain.todo;

import com.minseung.todo.domain.todo.enums.Category;
import com.minseung.todo.domain.todo.enums.Goal;
import com.minseung.todo.domain.todo.enums.Priority;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String summary;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private Goal goal;

    private LocalDateTime doStartDate;

    private LocalDateTime doEndDate;

    @Builder
    public Todo(String title, String summary, Category category, Priority priority, Goal goal, LocalDateTime doStartDate, LocalDateTime doEndDate) {
        this.title = title;
        this.summary = summary;
        this.category = category;
        this.priority = priority;
        this.goal = goal;
        this.doStartDate = doStartDate;
        this.doEndDate = doEndDate;
    }
}
