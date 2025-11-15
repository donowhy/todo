package com.minseung.todo.domain.user;

import com.minseung.todo.domain.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "user_setting")
public class UserSetting extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @Setter(AccessLevel.PACKAGE)
    private User user;

    @Column(nullable = false)
    private Integer defaultBlockMinutes; // 25, 50 등

    private LocalTime morningPlanningTime;   // null 허용
    private Integer weeklyReviewWeekday;     // 1~7
    private LocalTime weeklyReviewTime;

    private String notificationEmail;
    private String notificationKakaoId;

    @Column(nullable = false)
    private boolean emailEnabled;

    @Column(nullable = false)
    private boolean kakaoEnabled;

    @Column(nullable = false)
    private boolean pushEnabled;
}
