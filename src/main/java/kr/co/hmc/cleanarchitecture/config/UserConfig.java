package kr.co.hmc.cleanarchitecture.config;

import kr.co.hmc.cleanarchitecture.adapter.out.JpaUserRepositoryAdapter;
import kr.co.hmc.cleanarchitecture.domain.user.usecase.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    @Bean
    public UserUseCase userUseCase(JpaUserRepositoryAdapter jpaUserRepositoryAdapter) {
        return new UserUseCase(jpaUserRepositoryAdapter);
    }
}
