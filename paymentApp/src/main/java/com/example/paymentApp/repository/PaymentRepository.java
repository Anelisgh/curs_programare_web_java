package com.example.paymentApp.repository;

import com.example.paymentApp.model.Payment;
import com.example.paymentApp.model.PaymentType;
import com.example.paymentApp.model.StatusType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByPaymentTypeAndStatusType(PaymentType paymentType, StatusType statusType);
    List<Payment> findByStatusType(StatusType statusType);
    List<Payment> findByPaymentType(PaymentType paymentType);
    Optional<Payment> findByPaymentTypeAndCustomerAndAmount(
            PaymentType paymentType,
            String customer,
            double amount
    );

}
