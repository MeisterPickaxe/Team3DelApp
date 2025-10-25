package com.delivery_system.paymentservice.payment.presentation.dto;

import com.delivery_system.paymentservice.payment.entity.Payment;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDto {

    private String paymentKey;
    private String orderId;
    private Long amount;
    private String orderName;
    private String status;
    private String approvedAt;
    private String canceledAt;
    private String cancelReason;

    public static PaymentResponseDto from(Payment payment) {
        return PaymentResponseDto.builder()
                .paymentKey(payment.getPaymentKey())
                .orderId(payment.getOrderId())
                .amount(payment.getAmount())
                .orderName(payment.getOrderName())
                .status(payment.getStatus())
                .approvedAt(payment.getApprovedAt() != null ?
                        payment.getApprovedAt().toString() : null)
                .canceledAt(payment.getCanceledAt() != null ?
                        payment.getCanceledAt().toString() : null)
                .cancelReason(payment.getCancelReason())
                .build();
    }
}
