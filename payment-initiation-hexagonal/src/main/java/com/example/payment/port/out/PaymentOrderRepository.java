package com.example.payment.port.out;

import com.example.payment.domain.PaymentOrder;
import reactor.core.publisher.Mono;

public interface PaymentOrderRepository {
    Mono<PaymentOrder> save(PaymentOrder order);
    Mono<PaymentOrder> findById(String id);
}
