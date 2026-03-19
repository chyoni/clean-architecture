package kr.co.hmc.cleanarchitecture.adapter.in;

import kr.co.hmc.cleanarchitecture.domain.user.usecase.UserUseCase;
import kr.co.hmc.cleanarchitecture.domain.user.usecase.input.CreateUserInput;
import kr.co.hmc.cleanarchitecture.domain.user.usecase.output.CreateUserOutput;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserUseCase userUseCase;

    @PostMapping
    public ResponseEntity<CreateUserOutput> createUser(@RequestBody CreateUserInput input) {
        CreateUserOutput output = userUseCase.create(input);
        return ResponseEntity.status(HttpStatus.CREATED).body(output);
    }
}
