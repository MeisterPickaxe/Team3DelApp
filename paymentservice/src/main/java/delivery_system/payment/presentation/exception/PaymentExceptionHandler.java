package com.delivery_system.paymentservice.payment.presentation.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice(basePackages = "com.yourproject.payment")
public class PaymentExceptionHandler {

    @ExceptionHandler(PaymentException.class)
    public ResponseEntity<ErrorResponse> handlePaymentException(PaymentException e) {
        log.error("결제 예외 발생: {}", e.getMessage());

        ErrorResponse error = new ErrorResponse(
                e.getStatus().value(),
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(e.getStatus()).body(error);
    }

    @Getter
    @AllArgsConstructor
    static class ErrorResponse {
        private int code;
        private String message;
        private LocalDateTime timestamp;
    }
}