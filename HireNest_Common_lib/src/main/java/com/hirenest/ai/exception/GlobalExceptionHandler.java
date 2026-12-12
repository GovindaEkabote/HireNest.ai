package com.hirenest.ai.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private static final Logger LOGGER
            = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private ProblemDetail createProblem(
            HttpStatus status,
            String title,
            String details,
            String errorCode,
            HttpServletRequest request
            ){
        ProblemDetail problemDetail= ProblemDetail.forStatusAndDetail(
                status,
                details
        );
        problemDetail.setTitle(title);
        problemDetail.setInstance(URI.create(request.getRequestURI()));
        problemDetail.setProperty("errorCode", errorCode);
        problemDetail.setProperty("timestamp", Instant.now());

        return problemDetail;
    }

    @ExceptionHandler(NotFound.class)
    public ResponseEntity<ProblemDetail> handleJobNotFound(NotFound exception,
                                                         HttpServletRequest request){
        ProblemDetail problem = createProblem(
                HttpStatus.NOT_FOUND,
                "Not Found",
                exception.getMessage(),
                "NOT_FOUND",
                request
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(problem);
    }
    @ExceptionHandler(AlreadyAppliedException.class)
    public ResponseEntity<ProblemDetail> handleAlreadyAppliedException(NotFound exception,
                                                           HttpServletRequest request){
        ProblemDetail problem = createProblem(
                HttpStatus.ALREADY_REPORTED,
                "Already Applied ",
                exception.getMessage(),
                "ALREADY_REPORTED",
                request
        );
        return ResponseEntity
                .status(HttpStatus.ALREADY_REPORTED)
                .body(problem);
    }

    @ExceptionHandler(ExistException.class)
    public ResponseEntity<ProblemDetail> handleExistException(
            ExistException existException,
            HttpServletRequest request
    ){

        ProblemDetail problem = createProblem(
                HttpStatus.CONFLICT,
                "Already Exists",
                existException.getMessage(),
                "CONFLICT",
                request
        );
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problem);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ProblemDetail> badCredentialsException(
            ExistException existException,
            HttpServletRequest request
    ){

        ProblemDetail problem = createProblem(
                HttpStatus.BAD_REQUEST,
                "Bad Request",
                existException.getMessage(),
                "CONFLICT",
                request
        );
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problem);
    }


    @ExceptionHandler(DuplicateException.class)
    public ResponseEntity<ProblemDetail> handleDuplicateException(
            DuplicateException duplicateException,
            HttpServletRequest request
    ){

        ProblemDetail problem = createProblem(
                HttpStatus.CONFLICT,
                "Duplicate Found",
                duplicateException.getMessage(),
                "DUPLICATE_FOUND",
                request
        );
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problem);
    }
    // 3. Validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidationErrors(
            MethodArgumentNotValidException exception,
            HttpServletRequest request) {

        Map<String, String> validationErrors =
                exception.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .collect(Collectors.toMap(
                                error -> error.getField(),
                                error -> error.getDefaultMessage() == null
                                        ? "Invalid value"
                                        : error.getDefaultMessage(),
                                (first, second) -> first
                        ));

        ProblemDetail problem = createProblem(
                HttpStatus.BAD_REQUEST,
                "Validation Failed",
                "One or more fields contain invalid values",
                "VALIDATION_FAILED",
                request
        );

        problem.setProperty("errors", validationErrors);

        return ResponseEntity
                .badRequest()
                .body(problem);
    }

    // 4. Unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpectedException(
            Exception exception,
            HttpServletRequest request) {

        log.error(
                "Unexpected error while processing request: {}",
                request.getRequestURI(),
                exception
        );

        ProblemDetail problem = createProblem(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "An unexpected error occurred. Please try again later.",
                "INTERNAL_SERVER_ERROR",
                request
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(problem);
    }
}
