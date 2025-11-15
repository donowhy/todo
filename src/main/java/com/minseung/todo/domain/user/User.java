package com.minseung.todo.domain;

// domain/user/User.java
package com.example.time.domain.user;

import com.example.time.domain.common.BaseTimeEntity;
import com.example.time.domain.setting.UserSetting;
import jakarta.persistence.*;
import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users") // user 예약어 피하기
public class User extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 191)
    private String email;

    @Column(nullable = false, length = 255)
    private String passwordHash;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String timezone; // "Asia/Seoul" 등

    @Column
    private LocalDateTime deletedAt;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private UserSetting setting;

    public void attachSetting(UserSetting setting) {
        this.setting = setting;
        setting.setUser(this);
    }
}

