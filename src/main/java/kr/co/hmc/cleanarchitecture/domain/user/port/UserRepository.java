package kr.co.hmc.cleanarchitecture.domain.user.port;

import kr.co.hmc.cleanarchitecture.domain.user.model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByEmail(String email);
    User save(User user);
}
