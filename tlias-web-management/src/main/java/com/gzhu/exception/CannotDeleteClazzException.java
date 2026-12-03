package com.gzhu.exception;

public class CannotDeleteClazzException extends RuntimeException{
    public CannotDeleteClazzException(){}

    public CannotDeleteClazzException(String msg) {
        super(msg);
    }
}
