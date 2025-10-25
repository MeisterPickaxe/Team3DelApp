package Payment_system;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString


public class PaymentInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String orderId;

    @Column(unique = true)
    private String paymentKey;

    @Column(nullable = false)
    private Long amount;

    @Column(nullable = false)
    private String orderName;

    @Column(nullable = false)
    private String status;

    private LocalDateTime approvedAt;
    private LocalDateTime canceledAt;
    private String cancelReason;

    /**
     * 결제 생성
     */
    public static PaymentInfo create(String orderId, Long amount, String orderName) {
        PaymentInfo payment = new PaymentInfo();
        payment.orderId = orderId;
        payment.amount = amount;
        payment.orderName = orderName;
        payment.status = "READY";
        return payment;
    }

    public void approve(String paymentKey) {
        this.paymentKey = paymentKey;
        this.status = "DONE";
        this.approvedAt = LocalDateTime.now();
    }

    public void cancel(String reason) {
        this.status = "CANCELLED";
        this.canceledAt = LocalDateTime.now();
        this.cancelReason = reason;
    }

    public void fail(String reason) {
        this.status = "FAILED";
        this.cancelReason = reason;
    }
}
