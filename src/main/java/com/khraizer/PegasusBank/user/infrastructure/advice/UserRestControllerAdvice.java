package com.khraizer.PegasusBank.user.infrastructure.advice;

import com.khraizer.PegasusBank.user.application.exception.UserNotFoundException;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.HttpStatus;

@RestControllerAdvice
public class UserRestControllerAdvice {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> generalException(Exception ex){
        HttpStatus status = HttpStatus.CONFLICT;

        ProblemDetail problemDetail = ProblemDetail.forStatus(status);
        problemDetail.setTitle("Error general");
        problemDetail.setDetail(ex.getMessage());

        return ResponseEntity.status(status).body(problemDetail);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ProblemDetail> userNotFoundException(UserNotFoundException ex){
        HttpStatus status = HttpStatus.NOT_FOUND;
        ProblemDetail problemDetail = ProblemDetail.forStatus(status);
        problemDetail.setTitle("Error Searching User: ");
        problemDetail.setDetail(ex.getMessage());

        return ResponseEntity.status(status).body(problemDetail);
    }
}

