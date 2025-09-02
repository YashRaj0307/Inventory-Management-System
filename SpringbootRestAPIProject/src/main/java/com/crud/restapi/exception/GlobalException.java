//package com.crud.restapi.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@ControllerAdvice
//public class GlobalException {
//
//@ExceptionHandler(ProductNotFoundException.class)
//public ResponseEntity<String> handleNotFound(ProductNotFoundException ex) {
//    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
//}
//
//@ExceptionHandler(ProductAlreadyExistsException.class)
//public ResponseEntity<String> handleDuplicate(ProductAlreadyExistsException ex) {
//    return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
//}
//
//@ExceptionHandler(Exception.class)
//public ResponseEntity<String> handleGeneral(Exception ex) {
//    return new ResponseEntity<>("Error: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//}
