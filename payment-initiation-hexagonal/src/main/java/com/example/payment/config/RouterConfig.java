package com.example.payment.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.example.payment.api.dto.PaymentOrderRequest;
import com.example.payment.api.dto.PaymentOrderResponse;
import com.example.payment.api.dto.PaymentOrderStatusResponse;
import com.example.payment.adapter.in.rest.PaymentOrdersController;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterConfig {

    // We expose classic annotated controller endpoints; Router configuration kept for example
}
