package com.gzhu.exception;

import com.gzhu.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public Result otherException(Exception e) {
        log.error("出现异常：", e);
        return Result.error("未知错误");
    }

    @ExceptionHandler
    public Result duplicateKeyException(DuplicateKeyException e) {
        log.error("出现异常：", e);
        String entire = e.getMessage();
        String part = entire.substring(entire.indexOf("Duplicate entry"));
        String[] split = part.split(" ");
        return Result.error(split[2] + "已存在");
    }

    @ExceptionHandler
    public Result IllegalArgumentException(IllegalArgumentException e) {
        log.error("出现异常：", e);
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result MethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        return Result.error("输入格式错误！");
    }

    @ExceptionHandler
    public Result CannotDeleteDeptException(CannotDeleteDeptException e) {
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result CannotDeleteClassException(CannotDeleteClazzException e) {
        return Result.error(e.getMessage());
    }

}
