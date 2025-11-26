package com.example.payment.api.dto;

import jakarta.validation.constraints.NotBlank;

public class AccountDto {

	@NotBlank
	private String iban;

	public String getIban() {
		return iban;
	}

	public void setIban(String iban) {
		this.iban = iban;
	}
}