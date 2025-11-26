package com.example.payment.adapter.in.mapper;

import com.example.payment.api.dto.AccountDto;
import com.example.payment.api.dto.InstructedAmountDto;
import com.example.payment.api.dto.PaymentOrderRequest;
import com.example.payment.api.dto.PaymentOrderResponse;
import com.example.payment.domain.PaymentOrder;

public class PaymentOrderMapper {

	public static PaymentOrder toDomain(PaymentOrderRequest req) {
		PaymentOrder p = new PaymentOrder();

		// Account mapping
		if (req.getDebtorAccount() != null) {
			p.setDebtorAccount(req.getDebtorAccount().getIban());
		}

		if (req.getCreditorAccount() != null) {
			p.setCreditorAccount(req.getCreditorAccount().getIban());
		}

		// Amount mapping
		if (req.getInstructedAmount() != null) {
			p.setAmount(req.getInstructedAmount().getAmount());
			p.setCurrency(req.getInstructedAmount().getCurrency());
		}

		return p;
	}

	public static PaymentOrderResponse toResponse(PaymentOrder p) {
		PaymentOrderResponse r = new PaymentOrderResponse();

		r.setId(p.getId());

		// Rebuild nested objects for output
		AccountDto debtor = new AccountDto();
		debtor.setIban(p.getDebtorAccount());
		r.setDebtorAccount(debtor);

		AccountDto creditor = new AccountDto();
		creditor.setIban(p.getCreditorAccount());
		r.setCreditorAccount(creditor);

		InstructedAmountDto amount = new InstructedAmountDto();
		amount.setAmount(p.getAmount());
		amount.setCurrency(p.getCurrency());
		r.setInstructedAmount(amount);

		return r;
	}
}