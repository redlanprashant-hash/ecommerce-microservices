package com.ecommerce.paymentservice.serviceImpl;

import com.ecommerce.paymentservice.dto.PaymentResponseDto;
import com.ecommerce.paymentservice.model.Payment;
import com.ecommerce.paymentservice.model.PaymentStatus;
import com.ecommerce.paymentservice.repository.PaymentRepository;
import com.ecommerce.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;


    @Override
    public PaymentResponseDto createPayment(Long orderId, Long userId, BigDecimal amount) {

        Payment payment = Payment.builder()
                .orderId(orderId)
                .userId(userId)
                .amount(amount)
                .status(PaymentStatus.SUCCESS).build();

        Payment saved = paymentRepository.save(payment);

        return PaymentResponseDto.builder()
                .paymentId(saved.getId())
                .orderId(saved.getOrderId())
                .amount(saved.getAmount())
                .status(saved.getStatus().name())
                .createdAt(saved.getCreatedAt())
                .build();


    }
}
