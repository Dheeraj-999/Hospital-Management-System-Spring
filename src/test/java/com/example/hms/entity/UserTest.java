package com.example.hms.entity;

import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class UserTest {

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void persistsUserFields() {
        User user = createUser("alex@example.com");
        entityManager.persistAndFlush(user);
        Long userId = user.getId();
        entityManager.clear();

        User persistedUser = entityManager.find(User.class, userId);

        assertThat(persistedUser.getName()).isEqualTo("Alex User");
        assertThat(persistedUser.getEmail()).isEqualTo("alex@example.com");
        assertThat(persistedUser.getPassword()).isEqualTo("encoded-password");
        assertThat(persistedUser.getRole()).isEqualTo(Role.PATIENT);
    }

    @Test
    void rejectsDuplicateEmail() {
        entityManager.persistAndFlush(createUser("duplicate@example.com"));

        assertThatThrownBy(() ->
                entityManager.persistAndFlush(createUser("duplicate@example.com")))
                .isInstanceOf(PersistenceException.class);
    }

    private User createUser(String email) {
        User user = new User();
        user.setName("Alex User");
        user.setEmail(email);
        user.setPassword("encoded-password");
        user.setRole(Role.PATIENT);
        return user;
    }
}
