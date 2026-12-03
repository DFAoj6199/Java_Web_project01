package com.gzhu.exception;

public class CannotDeleteDeptException extends RuntimeException {
    public CannotDeleteDeptException(String message) {
        super(message);
    }
}
