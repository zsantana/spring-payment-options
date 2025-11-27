package com.payment.processor.repository;

import com.payment.processor.entities.Payment;
import com.payment.processor.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    Optional<Payment> findByTransactionId(String transactionId);
    
    List<Payment> findByCustomerId(String customerId);
    
    List<Payment> findByMerchantId(String merchantId);
    
    List<Payment> findByStatus(PaymentStatus status);
    
    List<Payment> findByCustomerIdAndStatus(String customerId, PaymentStatus status);
}