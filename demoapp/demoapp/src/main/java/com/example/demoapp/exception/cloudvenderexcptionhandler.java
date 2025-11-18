package com.example.demoapp.exception;

import org.apache.catalina.connector.Request;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.swing.text.html.parser.Entity;
@ControllerAdvice()

public class cloudvenderexcptionhandler {
    @ExceptionHandler(value=cloudvenderexptionnotfound.class)

    public ResponseEntity<Object> cloudevenderexptionnotfound(cloudvenderexptionnotfound cloudvenderexptionnotfound) {
        cloudvenderexception cloudvenderexception = new cloudvenderexception(
                cloudvenderexptionnotfound.getMessage(),
                cloudvenderexptionnotfound.getCause(),
                HttpStatus.NOT_FOUND
        );
        return new ResponseEntity<>(cloudvenderexception, HttpStatus.NOT_FOUND);

    }




}
