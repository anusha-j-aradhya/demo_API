package com.example.demoapp.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class responsecontroller {
    public static ResponseEntity<Object> responseObject(
            String message, HttpStatus httpStatus, Object responseObject
    )
    {
        Map<String,Object> response=new HashMap<>();
        response.put("message",message);
        response.put("status",httpStatus);
        response.put("responseObject",responseObject);


        return  new  ResponseEntity<>(response,httpStatus);

    }
}
