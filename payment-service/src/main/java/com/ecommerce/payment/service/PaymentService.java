package com.ecommerce.payment.service;


import com.ecommerce.payment.dto.PaymentResponse;
import com.ecommerce.payment.dto.PaymentStatusUpdateRequest;
import com.ecommerce.payment.dto.RequestPayment;

public interface PaymentService {
    PaymentResponse createPayment(RequestPayment request);
    PaymentResponse getPaymentByOrderId(String orderId);
    PaymentResponse updatePaymentStatus(Long PaymentId, PaymentStatusUpdateRequest request);
}
