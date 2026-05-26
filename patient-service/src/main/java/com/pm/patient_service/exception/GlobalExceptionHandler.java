package com.pm.patient_service.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    //It will handle all validation error when jpa validate the requestDTO in request
 /*   @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error->errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }*/
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex){
       Map<String, String> errors = new HashMap<>();

       ex.getBindingResult().getFieldErrors()
               .forEach(error->errors.put(error.getField(),error.getDefaultMessage()));
      return ResponseEntity.badRequest().body(errors);
   }

   /* @ExceptionHandler(EmailAlreadyExixtsException.class)
    public ResponseEntity<Map<String, String>> handleEmailAlreadyExistsException(EmailAlreadyExixtsException ex){
        log.warn("Email Addres Already Exist {}", ex.getMessage());
       Map<String, String> errors = new HashMap<>();
       errors.put("message", "Email address already exist");
       return ResponseEntity.badRequest().body(errors);
    }*/

    @ExceptionHandler(EmailAlreadyExixtsException.class)
    public ResponseEntity<Map<String, String>> handleEmailAlreadyExistsExeption(EmailAlreadyExixtsException ex){
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Email address already Exist");
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePatientNotFoundException(PatientNotFoundException ex){
        log.warn("Patient Not Found {}", ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put(("message"), "Patient Not Found!");
        return ResponseEntity.badRequest().body(errors);
    }

}
