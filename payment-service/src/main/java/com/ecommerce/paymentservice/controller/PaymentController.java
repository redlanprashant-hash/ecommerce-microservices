package com.ecommerce.paymentservice.controller;

import com.ecommerce.paymentservice.dto.PaymentRequestDto;
import com.ecommerce.paymentservice.dto.PaymentResponseDto;
import com.ecommerce.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponseDto> createPayment(
            @RequestHeader("X-User-Id") Long userId,
            @RequestBody PaymentRequestDto requestDto
    ) {
        PaymentResponseDto response = paymentService.createPayment(requestDto.getOrderId(), userId, requestDto.getAmount());
        return ResponseEntity.ok(response);


    }


}
