package com.example.hms.entity;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RoleTest {

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void everyRoleCanBePersistedAndLoaded() {
        for (Role role : Role.values()) {
            User user = new User();
            user.setName("Test User");
            user.setEmail(role.name().toLowerCase() + "@example.com");
            user.setPassword("encoded-password");
            user.setRole(role);
            entityManager.persistAndFlush(user);

            Long userId = user.getId();
            entityManager.clear();

            assertThat(entityManager.find(User.class, userId).getRole()).isEqualTo(role);
        }
    }
}
