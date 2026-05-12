package com.ecommerce.paymentservice.service;

import com.ecommerce.paymentservice.dto.PaymentResponseDto;
import com.ecommerce.paymentservice.model.Payment;

import java.math.BigDecimal;

public interface PaymentService {

    PaymentResponseDto createPayment(Long orderId, Long userId, BigDecimal amount);

}
