package com.example.paymentApp.service;
import com.example.paymentApp.dto.PaymentRequest;
import com.example.paymentApp.dto.PaymentResponse;
import com.example.paymentApp.exception.PaymentAlreadyCancelledException;
import com.example.paymentApp.exception.PaymentNotFoundException;
import com.example.paymentApp.model.PaymentType;
import com.example.paymentApp.model.StatusType;
import com.example.paymentApp.model.Payment;
import com.example.paymentApp.repository.PaymentRepository;
import com.example.paymentApp.mapper.PaymentMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    public PaymentService(PaymentRepository paymentRepository, PaymentMapper paymentMapper){
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
    }

    public PaymentResponse cancelPayment(PaymentRequest paymentRequest) {
        Payment payment = paymentMapper.toEntity(paymentRequest);
        Optional<Payment> existingPayment = paymentRepository.findByPaymentTypeAndCustomerAndAmount(
                payment.getPaymentType(),
                payment.getCustomer(),
                payment.getAmount()
        );
        // If the payment is not found in the database
        if (existingPayment.isEmpty()) {
            throw new PaymentNotFoundException("The payment does not exist.");
        }
        Payment foundPayment = existingPayment.get();
        // If the payment is already cancelled
        if (foundPayment.getStatusType() == StatusType.CANCELLED) {
            throw new PaymentAlreadyCancelledException("The payment is already cancelled.");
        }
        //  allows a user to cancel an existing payment in the database
        foundPayment.setStatusType(StatusType.CANCELLED);
        Payment updatedPayment = paymentRepository.save(foundPayment);
        return paymentMapper.toResponse(updatedPayment);
    }

    public PaymentResponse create(PaymentRequest paymentRequest){
        Payment payment = paymentMapper.toEntity(paymentRequest);
        Payment savedPayment = paymentRepository.save(payment);
        return paymentMapper.toResponse(savedPayment);
    }

    public List<PaymentResponse> getPayments(PaymentType paymentType, StatusType statusType) {
        List<Payment> payments;

        if (paymentType == null && statusType == null) {
            payments = paymentRepository.findAll();
        } else if (paymentType == null) {
            payments = paymentRepository.findByStatusType(statusType);
            if (payments.isEmpty()) {
                throw new PaymentNotFoundException("No payments found with the status: " + statusType);
            }
        } else if (statusType == null) {
            payments = paymentRepository.findByPaymentType(paymentType);
            if (payments.isEmpty()) {
                throw new PaymentNotFoundException("No payments found with the type: " + paymentType);
            }
        } else {
            payments = paymentRepository.findByPaymentTypeAndStatusType(paymentType, statusType);
            if (payments.isEmpty()) {
                throw new PaymentNotFoundException("No payments found with the type: " + paymentType + " and status: " + statusType);
            }
        }

        return payments.stream().map(paymentMapper::toResponse)
                .collect(Collectors.toList());
    }



}
