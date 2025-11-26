package com.example.payment.adapter.out;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.example.payment.domain.PaymentOrder;
import com.example.payment.port.out.PaymentOrderRepository;

import reactor.core.publisher.Mono;

@Repository
public class InMemoryPaymentOrderRepository implements PaymentOrderRepository {

    private final Map<String, PaymentOrder> store = new ConcurrentHashMap<>();

    @Override
    public Mono<PaymentOrder> save(PaymentOrder order) {
        order.setStatus(PaymentOrder.PaymentStatus.COMPLETED);
        store.put(order.getId(), order);
        return Mono.just(order);
    }

    @Override
    public Mono<PaymentOrder> findById(String id) {
        PaymentOrder o = store.get(id);
        return o == null ? Mono.empty() : Mono.just(o);
    }
}
