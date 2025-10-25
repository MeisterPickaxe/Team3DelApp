package com.delivery_system.paymentservice.payment.infrastructure.persistence;

import com.delivery_system.paymentservice.payment.domain.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentJpaRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByOrderId(String orderId);
    Optional<Payment> findByPaymentKey(String paymentKey);
    boolean existsByOrderId(String orderId);
}