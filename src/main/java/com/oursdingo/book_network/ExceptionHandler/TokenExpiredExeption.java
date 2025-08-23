package com.oursdingo.book_network.ExceptionHandler;

public class TokenExpiredExeption extends RuntimeException {
    public TokenExpiredExeption(String message) {
        super(message);
    }
}
