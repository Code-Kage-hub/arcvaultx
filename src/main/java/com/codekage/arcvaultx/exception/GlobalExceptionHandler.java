package com.codekage.arcvaultx.exception;

import com.codekage.arcvaultx.DTO.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(FolderNotFoundException.class)
    public ResponseEntity<ErrorResponse> getErrorMsg(FolderNotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(
                        new ErrorResponse(
                                exception.getMessage(),
                                HttpStatus.NOT_FOUND.value(),
                                LocalDateTime.now()
                        )
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> getErrorMsg(Exception exception){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        new ErrorResponse(
                                "INTERNAL SERVER ERROR",
                                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                                LocalDateTime.now()
                        )
                );
    }

}
