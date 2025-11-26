package com.example.payment.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PaymentOrderRequest {

	@NotBlank
	private String externalReference;

	@NotNull
	private AccountDto debtorAccount;

	@NotNull
	private AccountDto creditorAccount;

	@NotNull
	private InstructedAmountDto instructedAmount;

	private String remittanceInformation;

	@NotBlank
	private String requestedExecutionDate;

	// Getters & setters

	public String getExternalReference() {
		return externalReference;
	}

	public void setExternalReference(String externalReference) {
		this.externalReference = externalReference;
	}

	public AccountDto getDebtorAccount() {
		return debtorAccount;
	}

	public void setDebtorAccount(AccountDto debtorAccount) {
		this.debtorAccount = debtorAccount;
	}

	public AccountDto getCreditorAccount() {
		return creditorAccount;
	}

	public void setCreditorAccount(AccountDto creditorAccount) {
		this.creditorAccount = creditorAccount;
	}

	public InstructedAmountDto getInstructedAmount() {
		return instructedAmount;
	}

	public void setInstructedAmount(InstructedAmountDto instructedAmount) {
		this.instructedAmount = instructedAmount;
	}

	public String getRemittanceInformation() {
		return remittanceInformation;
	}

	public void setRemittanceInformation(String remittanceInformation) {
		this.remittanceInformation = remittanceInformation;
	}

	public String getRequestedExecutionDate() {
		return requestedExecutionDate;
	}

	public void setRequestedExecutionDate(String requestedExecutionDate) {
		this.requestedExecutionDate = requestedExecutionDate;
	}

}