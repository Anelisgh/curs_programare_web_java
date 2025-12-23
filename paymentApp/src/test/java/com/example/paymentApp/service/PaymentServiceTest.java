package com.example.paymentApp.service;

import com.example.paymentApp.dto.PaymentRequest;
import com.example.paymentApp.dto.PaymentResponse;
import com.example.paymentApp.exception.PaymentNotFoundException;
import com.example.paymentApp.mapper.PaymentMapper;
import com.example.paymentApp.model.Payment;
import com.example.paymentApp.model.PaymentType;
import com.example.paymentApp.model.StatusType;
import com.example.paymentApp.repository.PaymentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private PaymentMapper paymentMapper;

    @InjectMocks
    private PaymentService paymentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void cancelPayment_shouldThrowPaymentNotFoundException_whenPaymentDoesNotExist() {
        // Arrange
        PaymentRequest request = new PaymentRequest(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        when(paymentMapper.toEntity(any(PaymentRequest.class))).thenReturn(new Payment());
        when(paymentRepository.findByPaymentTypeAndCustomerAndAmount(any(PaymentType.class), anyString(), anyDouble()))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(PaymentNotFoundException.class, () -> paymentService.cancelPayment(request));
    }

    @Test
    void cancelPayment_shouldThrowPaymentAlreadyCancelledException_whenPaymentIsAlreadyCancelled() {
        // Arrange
        PaymentRequest request = new PaymentRequest(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        Payment existingPayment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.CANCELLED);
        when(paymentMapper.toEntity(any(PaymentRequest.class))).thenReturn(new Payment());
        when(paymentRepository.findByPaymentTypeAndCustomerAndAmount(any(PaymentType.class), anyString(), anyDouble()))
                .thenReturn(Optional.of(existingPayment));

        // Act & Assert
        assertThrows(PaymentNotFoundException.class, () -> paymentService.cancelPayment(request));
    }

    @Test
    void cancelPayment_shouldUpdateStatusToCancelled_whenPaymentExistsAndIsNotCancelled() {
        // Arrange
        PaymentRequest request = new PaymentRequest(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        Payment existingPayment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        Payment cancelledPayment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.CANCELLED);
        PaymentResponse paymentResponse = new PaymentResponse(PaymentType.ONLINE, "Customer1", 100.0, StatusType.CANCELLED);

        when(paymentMapper.toEntity(any(PaymentRequest.class))).thenReturn(existingPayment);
        when(paymentRepository.findByPaymentTypeAndCustomerAndAmount(any(PaymentType.class), anyString(), anyDouble()))
                .thenReturn(Optional.of(existingPayment));
        when(paymentRepository.save(any(Payment.class))).thenReturn(cancelledPayment);
        when(paymentMapper.toResponse(any(Payment.class))).thenReturn(paymentResponse);

        // Act
        PaymentResponse response = paymentService.cancelPayment(request);

        // Assert
        assertNotNull(response);
        verify(paymentRepository).save(existingPayment);
        assertEquals(StatusType.CANCELLED, existingPayment.getStatusType());
    }

    @Test
    void createPayment_shouldSaveAndReturnPaymentResponse() {
        // Arrange
        PaymentRequest request = new PaymentRequest(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        Payment payment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        Payment savedPayment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        PaymentResponse response = new PaymentResponse(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);

        when(paymentMapper.toEntity(any(PaymentRequest.class))).thenReturn(payment);
        when(paymentRepository.save(any(Payment.class))).thenReturn(savedPayment);
        when(paymentMapper.toResponse(any(Payment.class))).thenReturn(response);

        // Act
        PaymentResponse result = paymentService.create(request);

        // Assert
        assertNotNull(result);
        verify(paymentRepository).save(payment);
    }

    @Test
    void getPayments_shouldReturnAllPayments_whenNoFilterApplied() {
        // Arrange
        Payment payment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        PaymentResponse paymentResponse = new PaymentResponse(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        when(paymentRepository.findAll()).thenReturn(Collections.singletonList(payment));
        when(paymentMapper.toResponse(any(Payment.class))).thenReturn(paymentResponse);

        // Act
        List<PaymentResponse> responses = paymentService.getPayments(null, null);

        // Assert
        assertFalse(responses.isEmpty());
        verify(paymentRepository).findAll();
    }

    @Test
    void getPayments_shouldThrowPaymentNotFoundException_whenNoPaymentsFoundByStatus() {
        // Arrange
        when(paymentRepository.findByStatusType(any(StatusType.class))).thenReturn(Collections.emptyList());

        // Act & Assert
        assertThrows(PaymentNotFoundException.class, () -> paymentService.getPayments(null, StatusType.NEW));
    }

    @Test
    void getPayments_shouldThrowPaymentNotFoundException_whenNoPaymentsFoundByType() {
        // Arrange
        when(paymentRepository.findByPaymentType(any(PaymentType.class))).thenReturn(Collections.emptyList());

        // Act & Assert
        assertThrows(PaymentNotFoundException.class, () -> paymentService.getPayments(PaymentType.ONLINE, null));
    }

    @Test
    void getPayments_shouldReturnPayments_whenFilteredByTypeAndStatus() {
        // Arrange
        Payment payment = new Payment(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        PaymentResponse paymentResponse = new PaymentResponse(PaymentType.ONLINE, "Customer1", 100.0, StatusType.NEW);
        when(paymentRepository.findByPaymentTypeAndStatusType(any(PaymentType.class), any(StatusType.class)))
                .thenReturn(Collections.singletonList(payment));
        when(paymentMapper.toResponse(any(Payment.class))).thenReturn(paymentResponse);

        // Act
        List<PaymentResponse> responses = paymentService.getPayments(PaymentType.ONLINE, StatusType.NEW);

        // Assert
        assertFalse(responses.isEmpty());
        verify(paymentRepository).findByPaymentTypeAndStatusType(PaymentType.ONLINE, StatusType.NEW);
    }
}
