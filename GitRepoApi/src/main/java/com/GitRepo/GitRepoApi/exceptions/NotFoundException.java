package com.GitRepo.GitRepoApi.exceptions;

// Runtime exception raised when a requested resource cannot be found.
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
