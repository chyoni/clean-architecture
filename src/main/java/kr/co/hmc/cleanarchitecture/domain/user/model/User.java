package kr.co.hmc.cleanarchitecture.domain.user.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class User {

    private Long id;
    private String email;
    private String name;
    private LocalDateTime createdAt;

    public static User createUser(String email, String name) {
        User user = new User();
        user.email = email;
        user.name = name;
        user.createdAt = LocalDateTime.now();
        return user;
    }

    public static User from(Long id, String email, String name, LocalDateTime createdAt) {
        User user = new User();
        user.id = id;
        user.email = email;
        user.name = name;
        user.createdAt = createdAt;
        return user;
    }
}
