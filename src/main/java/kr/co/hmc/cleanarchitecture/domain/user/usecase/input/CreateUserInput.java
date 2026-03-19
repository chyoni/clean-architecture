package kr.co.hmc.cleanarchitecture.domain.user.usecase.input;

import java.time.LocalDateTime;

public record CreateUserInput(String email, String name) {
}
