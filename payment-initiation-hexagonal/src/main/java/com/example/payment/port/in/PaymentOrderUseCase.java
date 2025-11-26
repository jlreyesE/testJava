package com.example.payment.port.in;

import com.example.payment.domain.PaymentOrder;
import reactor.core.publisher.Mono;

public interface PaymentOrderUseCase {
    Mono<PaymentOrder> create(PaymentOrder paymentOrder);
    Mono<PaymentOrder> getById(String id);
}
