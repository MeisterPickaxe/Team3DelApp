package Payment_system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentInfo, Long> {

    Optional<PaymentInfo> findByOrderId(String orderId);

    Optional<PaymentInfo> findByPaymentKey(String paymentKey);

    boolean existsAllByOrderId(String orderId);
}