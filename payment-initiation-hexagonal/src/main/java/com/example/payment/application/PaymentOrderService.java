package com.example.payment.application;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.payment.domain.PaymentOrder;
import com.example.payment.port.in.PaymentOrderUseCase;
import com.example.payment.port.out.PaymentOrderRepository;

import reactor.core.publisher.Mono;

@Service
public class PaymentOrderService implements PaymentOrderUseCase {

    private final PaymentOrderRepository repository;

    public PaymentOrderService(PaymentOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<PaymentOrder> create(PaymentOrder paymentOrder) {
        if (paymentOrder.getId() == null || paymentOrder.getId().isEmpty()) {
            paymentOrder.setId(UUID.randomUUID().toString());
        }
        paymentOrder.setStatus(PaymentOrder.PaymentStatus.PROCESSING);
        return repository.save(paymentOrder);
    }

    @Override
    public Mono<PaymentOrder> getById(String id) {
        return repository.findById(id);
    }
}
