package com.minseung.todo.domain;

import com.minseung.todo.domain.task.entity.enums.GoalStatus;
import com.minseung.todo.domain.user.User;
import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDate;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "goal")
public class Goal extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "text")
    private String description;

    @Column(length = 50)
    private String category;      // "study", "career", ...

    private LocalDate targetStartDate;
    private LocalDate targetEndDate;

    private Integer priority;     // 1~5

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private GoalStatus status;
}
