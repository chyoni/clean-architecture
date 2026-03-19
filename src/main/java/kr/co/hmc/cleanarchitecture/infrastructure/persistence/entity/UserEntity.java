package kr.co.hmc.cleanarchitecture.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Getter
@ToString
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public static UserEntity createUserEntity(String email, String name) {
        UserEntity userEntity = new UserEntity();
        userEntity.email = email;
        userEntity.name = name;
        userEntity.createdAt = LocalDateTime.now();
        return userEntity;
    }

}
