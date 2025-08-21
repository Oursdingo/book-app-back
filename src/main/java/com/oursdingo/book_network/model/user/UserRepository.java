package com.oursdingo.book_network.model.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsById(Integer id);

    boolean existsByFirstNameAndLastName(String firstName, String lastName);
}
