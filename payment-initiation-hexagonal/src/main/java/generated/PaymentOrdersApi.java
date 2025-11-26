package generated;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.payment.api.dto.PaymentOrderRequest;
import com.example.payment.api.dto.PaymentOrderResponse;
import com.example.payment.api.dto.PaymentOrderStatusResponse;

import reactor.core.publisher.Mono;

@RequestMapping("/payment-initiation")
public interface PaymentOrdersApi {

    @PostMapping("/payment-orders")
    Mono<ResponseEntity<PaymentOrderResponse>> createPaymentOrder(
            @RequestBody PaymentOrderRequest request);

    @GetMapping("/payment-orders/{id}")
    Mono<ResponseEntity<PaymentOrderResponse>> getPaymentOrder(
            @PathVariable String id);

    @GetMapping("/payment-orders/{id}/status")
    Mono<ResponseEntity<PaymentOrderStatusResponse>> getPaymentOrderStatus(
            @PathVariable String id);
}
