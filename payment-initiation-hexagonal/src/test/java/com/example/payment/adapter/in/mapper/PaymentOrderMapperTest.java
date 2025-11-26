package com.example.payment.adapter.in.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.example.payment.api.dto.AccountDto;
import com.example.payment.api.dto.InstructedAmountDto;
import com.example.payment.api.dto.PaymentOrderRequest;
import com.example.payment.domain.PaymentOrder;

public class PaymentOrderMapperTest {

	@Test
	void toDomain_and_back() {

		// DTO anidado
		AccountDto debtor = new AccountDto();
		debtor.setIban("D-1");

		AccountDto creditor = new AccountDto();
		creditor.setIban("C-1");

		InstructedAmountDto instructed = new InstructedAmountDto();
		instructed.setAmount(100.0);
		instructed.setCurrency("USD");

		PaymentOrderRequest req = new PaymentOrderRequest();
		req.setExternalReference("instr-1");
		req.setDebtorAccount(debtor);
		req.setCreditorAccount(creditor);
		req.setInstructedAmount(instructed);
		req.setRemittanceInformation("Pago test");
		req.setRequestedExecutionDate("2025-10-31");

		// Ejecutar mapper
		PaymentOrder domain = PaymentOrderMapper.toDomain(req);

		// Validar que se mapea correctamente
		assertThat(domain.getInstructionId()).isEqualTo("instr-1");
		assertThat(domain.getDebtorAccount()).isEqualTo("D-1");
		assertThat(domain.getCreditorAccount()).isEqualTo("C-1");
		assertThat(domain.getAmount()).isEqualTo(100.0);
		assertThat(domain.getCurrency()).isEqualTo("USD");
	}
}
