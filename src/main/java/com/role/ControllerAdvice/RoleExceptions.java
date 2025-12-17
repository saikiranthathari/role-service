package com.role.ControllerAdvice;

import javax.management.relation.RoleNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RoleExceptions {

    @ExceptionHandler(RoleNotFoundException.class)
    private ResponseEntity<RoleApiResponseStatus> handlerForRoleNotFoundException(String message) {
        RoleApiResponseStatus roleApiResponseStatus = RoleApiResponseStatus.builder()
                .message(message)
                .actionStatus(true)
                .apiStatusCode(HttpStatus.NOT_FOUND)
                .build();
        return new ResponseEntity<>(roleApiResponseStatus, HttpStatus.NOT_FOUND);
    }
}
