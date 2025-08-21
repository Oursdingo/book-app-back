package com.oursdingo.book_network.model.user.Token;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Integer> {

    boolean existsByToken(String token);

    boolean existsByUserId(Integer userId);

    Optional<Token> findByToken(String token);

    Token findByUserId(Integer userId);
}
