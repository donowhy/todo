package com.minseung.todo.domain.task.entity;

import com.minseung.todo.domain.BaseTimeEntity;
import com.minseung.todo.domain.project.Project;
import com.minseung.todo.domain.task.entity.enums.TaskStatus;
import com.minseung.todo.domain.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "task")
public class Task extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "text")
    private String description;

    private Integer importanceLevel;      // 1~5
    private Integer urgencyLevel;        // 1~5

    private Integer priorityRank;        // 오늘/이번주 순위

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TaskStatus status;

    private LocalDateTime dueAt;

    private Integer estimatedMinutes;
    private Integer actualMinutes;       // 집계 캐시용

    private LocalDateTime completedAt;
    private LocalDateTime deletedAt;
}

