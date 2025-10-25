package com.delivery_system.paymentservice.payment.presentation.controller;

import com.delivery_system.payment.application.service.PaymentService;
package com.delivery_system.paymentservice.payment.presentation.dto.PaymentConfirmRequestDto;
import com.delivery_system.paymentservice.payment.presentation.dto.PaymentCancelRequestDto;
import com.delivery_system.paymentservice.payment.presentation.dto.PaymentResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/confirm")
    public ResponseEntity<PaymentResponseDto> confirmPayment(
            @RequestBody PaymentConfirmRequestDto request) {

        log.info("결제 승인 요청: {}", request);

        PaymentResponseDto response = paymentService.confirmPayment(
                request.getPaymentKey(),
                request.getOrderId(),
                request.getAmount()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{paymentKey}/cancel")
    public ResponseEntity<PaymentResponseDto> cancelPayment(
            @PathVariable String paymentKey,
            @RequestBody PaymentCancelRequestDto request) {

        PaymentResponseDto response = paymentService.cancelPayment(
                paymentKey,
                request.getCancelReason()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders/{orderId}")
    public ResponseEntity<PaymentResponseDto> getPayment(@PathVariable String orderId) {
        PaymentResponseDto response = paymentService.getPaymentByOrderId(orderId);
        return ResponseEntity.ok(response);
    }
}