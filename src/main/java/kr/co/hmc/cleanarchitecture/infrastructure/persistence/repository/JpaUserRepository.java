package kr.co.hmc.cleanarchitecture.infrastructure.persistence.repository;

import kr.co.hmc.cleanarchitecture.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Integer> {

    Optional<UserEntity> findByEmail(String email);
}
