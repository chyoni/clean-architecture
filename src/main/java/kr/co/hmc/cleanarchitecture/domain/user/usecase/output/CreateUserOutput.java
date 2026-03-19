package kr.co.hmc.cleanarchitecture.domain.user.usecase.output;

import java.time.LocalDateTime;

public record CreateUserOutput(Long id, String email, String name, LocalDateTime createdAt) {
}
