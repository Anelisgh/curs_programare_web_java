package com.example.paymentApp.mapper;
import com.example.paymentApp.dto.PaymentRequest;
import com.example.paymentApp.dto.PaymentResponse;
import com.example.paymentApp.model.Payment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    Payment toEntity(PaymentRequest paymentRequest);
    PaymentResponse toResponse(Payment payment);
}
