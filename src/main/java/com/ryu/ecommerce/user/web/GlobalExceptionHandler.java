// ecommerce-user-service/src/main/java/com/ryu/ecommerce/user/web/GlobalExceptionHandler.java
package com.ryu.ecommerce.user.web;

import com.ryu.ecommerce.user.service.UserCommandService.DuplicateEmailException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateEmailException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleDup() {
        return Map.of("code","EMAIL_EXISTS","message","이미 가입된 이메일입니다.");
    }

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidation(org.springframework.web.bind.MethodArgumentNotValidException e) {
        var field = e.getBindingResult().getFieldErrors().stream().findFirst().map(fe -> fe.getField()).orElse("field");
        return Map.of("code","BAD_REQUEST","message","유효하지 않은 입력입니다.","field", field);
    }
}
