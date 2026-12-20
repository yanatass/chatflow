package com.example.chatflow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> notFound(NotFoundException exception) {
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<String> alreadyExists(AlreadyExistsException exception) {
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> methodArgumentNotValid(MethodArgumentNotValidException exception) {  //map <ключь, значение>
        Map<String, String> error = new HashMap<>();
        for(FieldError errors : exception.getBindingResult().getFieldErrors()) {  //ex.результат_проверки(отчет).достает_из_отчета_список_ошибок
            error.put(errors.getField(), errors.getDefaultMessage());  //errors.в_каком_поле_ошибка.что_не_так
        }
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<String> invalidCredentials(InvalidCredentialsException exception) {
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(NotChannelMemberException.class)
    public ResponseEntity<String> notChannelMember(NotChannelMemberException exception) {
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.FORBIDDEN);
    }
}

