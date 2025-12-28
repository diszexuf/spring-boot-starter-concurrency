package com.github.diszexuf.spring.boot.starter.springbootstarterconcurrency.exception;

public class ConcurrencyStartupException extends RuntimeException{

    public ConcurrencyStartupException() {
    }

    public ConcurrencyStartupException(String message) {
        super(message);
    }
}
