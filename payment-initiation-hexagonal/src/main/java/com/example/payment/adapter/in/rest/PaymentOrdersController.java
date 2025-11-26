package com.example.payment.adapter.in.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.payment.adapter.in.mapper.PaymentOrderMapper;
import com.example.payment.api.dto.PaymentOrderRequest;
import com.example.payment.api.dto.PaymentOrderResponse;
import com.example.payment.api.dto.PaymentOrderStatusResponse;
import com.example.payment.domain.PaymentOrder;
import com.example.payment.port.in.PaymentOrderUseCase;

import generated.PaymentOrdersApi;
import reactor.core.publisher.Mono;

@RestController
public class PaymentOrdersController implements PaymentOrdersApi {

	private final PaymentOrderUseCase useCase;

	public PaymentOrdersController(PaymentOrderUseCase useCase) {
		this.useCase = useCase;
	}

	@Override
	public Mono<ResponseEntity<PaymentOrderResponse>> createPaymentOrder(PaymentOrderRequest request) {
		PaymentOrder domain = PaymentOrderMapper.toDomain(request);
		return useCase.create(domain)
				.map(saved -> ResponseEntity.status(201).body(PaymentOrderMapper.toResponse(saved)));
	}

	@Override
	public Mono<ResponseEntity<PaymentOrderResponse>> getPaymentOrder(String id) {
		return useCase.getById(id).map(found -> ResponseEntity.ok(PaymentOrderMapper.toResponse(found)))
				.switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
	}

	@Override
	public Mono<ResponseEntity<PaymentOrderStatusResponse>> getPaymentOrderStatus(String id) {
		return useCase.getById(id).map(found -> {
			PaymentOrderStatusResponse r = new PaymentOrderStatusResponse();
			r.setId(found.getId());
			r.setStatus(found.getStatus().name());
			return ResponseEntity.ok(r);
		}).switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
	}
}
