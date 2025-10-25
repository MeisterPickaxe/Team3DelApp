package com.delivery_system.paymentservice.payment.presentation.dto;

import lombok.*;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentCancelRequestDto {

    @NotBlank(message = "취소 사유는 필수입니다")
    private String cancelReason;
}