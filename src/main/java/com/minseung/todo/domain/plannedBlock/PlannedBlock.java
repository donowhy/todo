package com.minseung.todo.domain.plannedBlock;

import com.minseung.todo.domain.BaseTimeEntity;
import com.minseung.todo.domain.project.Project;
import com.minseung.todo.domain.task.entity.Task;
import com.minseung.todo.domain.task.entity.enums.BlockType;
import com.minseung.todo.domain.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "planned_block")
public class PlannedBlock extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id")
    private Task task;

    @Column(nullable = false)
    private boolean recurring;

    // recurring용
    private Integer weekday;         // 1~7, null이면 사용 안함

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    // 단일 날짜용
    private LocalDate specificDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BlockType blockType;

    @Column(length = 100)
    private String location;

    @Column(columnDefinition = "text")
    private String note;
}

