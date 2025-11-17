package com.progfilthi.filthitask.globalExceptionHandler;

import com.progfilthi.filthitask.models.dto.ApiResponseError;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseError> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String , String>errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        String message = "Validation failed: " + errors.keySet();

        ApiResponseError apiResponseError = new ApiResponseError(
                message,
                request.getRequestURI(),
                HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(apiResponseError, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ApiResponseError> handleResourceNotFoundException(ResourceNotFound ex, HttpServletRequest request){
        ApiResponseError apiResponseError = new ApiResponseError(
                ex.getMessage(),
                request.getRequestURI(),
                HttpStatus.NOT_FOUND.value(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(apiResponseError, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(ResourceConflict.class)
    public ResponseEntity<ApiResponseError> handleResourceConflictException(ResourceConflict ex, HttpServletRequest request){
        ApiResponseError apiResponseError = new ApiResponseError(
                ex.getMessage(),
                request.getRequestURI(),
                HttpStatus.CONFLICT.value(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(apiResponseError, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleGenericException(Exception ex, HttpServletRequest request){
        ApiResponseError apiResponseError = new ApiResponseError(
                ex.getMessage(),
                request.getRequestURI(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                LocalDateTime.now()
        );
        
        log.error("Unhandled exception: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(apiResponseError, HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
