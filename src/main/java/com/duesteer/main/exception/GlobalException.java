package com.duesteer.main.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.duesteer.main.DTO.APIErrorResponse;

import tools.jackson.core.JacksonException.Reference;
import tools.jackson.databind.DatabindException;

@RestControllerAdvice
public class GlobalException {
        private static final Logger logger = LoggerFactory.getLogger(GlobalException.class);

        @ExceptionHandler(ProductNotFoundException.class)
        public ResponseEntity<APIErrorResponse> handleProductNotFound(
                        ProductNotFoundException exception) {
                System.out.println("Handling ProductNotFoundException: " + exception.getMessage());

                APIErrorResponse response = new APIErrorResponse(
                                exception.getMessage(),
                                null,
                                LocalDateTime.now());

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(response);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<APIErrorResponse> handleValidationErrors(
                        MethodArgumentNotValidException exception) {

                Map<String, String> errors = new HashMap<>();

                exception.getBindingResult()
                                .getFieldErrors()
                                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

                APIErrorResponse response = new APIErrorResponse(
                                "Validation failed",
                                errors,
                                LocalDateTime.now());

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(response);
        }

        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<APIErrorResponse> handleHttpMessageNotReadable(
                        HttpMessageNotReadableException exception) {

                Map<String, String> errors = new HashMap<>();

                Throwable cause = exception;

                while (cause != null) {
                        if (cause instanceof DatabindException mappingException) {

                                for (Reference reference : mappingException.getPath()) {
                                        String field = reference.getPropertyName();

                                        if (field != null) {
                                                errors.put(field, "Invalid data type or value");
                                        }
                                }

                                break;
                        }

                        cause = cause.getCause();
                }

                APIErrorResponse response = new APIErrorResponse(
                                "Invalid request body",
                                errors.isEmpty() ? null : errors,
                                LocalDateTime.now());

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(response);
        }

        @ExceptionHandler(NoResourceFoundException.class)
        public ResponseEntity<APIErrorResponse> handleNotFound(
                        NoResourceFoundException exception) {

                APIErrorResponse response = new APIErrorResponse(
                                "Endpoint not found",
                                null,
                                LocalDateTime.now());

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(response);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<APIErrorResponse> handleGenericException(
                        Exception exception) {

                logger.error("Unexpected server error", exception);

                APIErrorResponse response = new APIErrorResponse(
                                "Something went wrong. Please try again later.",
                                null,
                                LocalDateTime.now());

                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(response);
        }
}