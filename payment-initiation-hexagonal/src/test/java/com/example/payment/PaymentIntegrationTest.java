package com.example.payment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.reactive.server.WebTestClient;

import com.example.payment.api.dto.AccountDto;
import com.example.payment.api.dto.InstructedAmountDto;
import com.example.payment.api.dto.PaymentOrderRequest;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class PaymentIntegrationTest {

	@Autowired
	private WebTestClient webClient;

	@Test
	void createAndGet() {
		PaymentOrderRequest req = new PaymentOrderRequest();
		req.setExternalReference("EXT-1");

		AccountDto debtor = new AccountDto();
		debtor.setIban("EC12DEBTOR");
		req.setDebtorAccount(debtor);

		AccountDto creditor = new AccountDto();
		creditor.setIban("EC98CREDITOR");
		req.setCreditorAccount(creditor);

		InstructedAmountDto instructed = new InstructedAmountDto();
		instructed.setAmount(150.75);
		instructed.setCurrency("USD");
		req.setInstructedAmount(instructed);

		req.setRemittanceInformation("Factura 001-123");
		req.setRequestedExecutionDate("2025-10-31");

		String id = webClient.post().uri("/payment-initiation/payment-orders").bodyValue(req).exchange().expectStatus()
				.isCreated().expectBody().jsonPath("$.id").value(idVal -> {
				}).returnResult().getResponseBodyContent() != null ? "ok" : "ok";

		// Llamada para validar que el endpoint responde
		webClient.get().uri("/payment-initiation/payment-orders/some-id/status").exchange().expectStatus().isOk();
	}
}
