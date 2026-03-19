package kr.co.hmc.cleanarchitecture.domain.user.usecase;

import kr.co.hmc.cleanarchitecture.domain.user.model.User;
import kr.co.hmc.cleanarchitecture.domain.user.port.UserRepository;
import kr.co.hmc.cleanarchitecture.domain.user.usecase.input.CreateUserInput;
import kr.co.hmc.cleanarchitecture.domain.user.usecase.output.CreateUserOutput;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    public CreateUserOutput create(CreateUserInput input) {
        userRepository.findByEmail(input.email())
                .ifPresent(existing -> {
                    throw new IllegalStateException("User with email " + input.email() + " already exists");
                });

        User user = User.createUser(input.email(), input.name());
        User saved = userRepository.save(user);

        return new CreateUserOutput(saved.getId(), saved.getEmail(), saved.getName(), saved.getCreatedAt());
    }
}
