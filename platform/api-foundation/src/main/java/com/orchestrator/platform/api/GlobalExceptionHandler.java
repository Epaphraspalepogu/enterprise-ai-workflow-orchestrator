package com.orchestrator.platform.api;

import com.orchestrator.platform.errors.ApplicationException;
import com.orchestrator.platform.errors.ErrorHttpStatusMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorResponse> handleApplicationException(ApplicationException exception, HttpServletRequest request) {
        APIError error = new APIError(
                exception.getErrorCode().name(),
                exception.getMessage(),
                exception.getDetails(),
                request.getHeader("X-Request-Id")
        );
        int status = ErrorHttpStatusMapper.statusFor(exception.getErrorCode());
        return ResponseEntity.status(status).body(new ErrorResponse(error));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationResponse> handleValidationException(MethodArgumentNotValidException exception,
                                                                        HttpServletRequest request) {
        List<String> fieldErrors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .toList();
        APIError error = new APIError("VALIDATION_ERROR", "Validation failed", Map.of(), request.getHeader("X-Request-Id"));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ValidationResponse(error, fieldErrors));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception exception, HttpServletRequest request) {
        APIError error = new APIError("INTERNAL_ERROR", exception.getMessage(), Map.of(), request.getHeader("X-Request-Id"));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorResponse(error));
    }
}