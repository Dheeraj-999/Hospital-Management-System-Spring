package com.example.hms.repository;

import com.example.hms.entity.Role;
import com.example.hms.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:user-role-tests;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByEmailReturnsStoredUserAndRole() {
        User user = new User();
        user.setName("Avery Admin");
        user.setEmail("avery@example.com");
        user.setPassword("encoded-password");
        user.setRole(Role.ADMIN);
        userRepository.save(user);

        assertThat(userRepository.findByEmail("avery@example.com"))
                .isPresent()
                .get()
                .extracting(User::getRole)
                .isEqualTo(Role.ADMIN);
    }

    @Test
    void existsByEmailReflectsStoredUsers() {
        assertThat(userRepository.existsByEmail("patient@example.com")).isFalse();

        User user = new User();
        user.setName("Pat Patient");
        user.setEmail("patient@example.com");
        user.setPassword("encoded-password");
        user.setRole(Role.PATIENT);
        userRepository.save(user);

        assertThat(userRepository.existsByEmail("patient@example.com")).isTrue();
    }
}
