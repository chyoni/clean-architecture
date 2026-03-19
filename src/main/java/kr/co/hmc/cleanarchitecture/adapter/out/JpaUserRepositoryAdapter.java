package kr.co.hmc.cleanarchitecture.adapter.out;

import kr.co.hmc.cleanarchitecture.domain.user.model.User;
import kr.co.hmc.cleanarchitecture.domain.user.port.UserRepository;
import kr.co.hmc.cleanarchitecture.infrastructure.persistence.entity.UserEntity;
import kr.co.hmc.cleanarchitecture.infrastructure.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaUserRepositoryAdapter implements UserRepository {

    private final JpaUserRepository jpaUserRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
                .map(this::toDomain);
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = UserEntity.createUserEntity(user.getEmail(), user.getName());
        return toDomain(jpaUserRepository.save(userEntity));
    }

    private User toDomain(UserEntity userEntity) {
        return User.from(
                userEntity.getId(),
                userEntity.getEmail(),
                userEntity.getName(),
                userEntity.getCreatedAt()
        );
    }
}
