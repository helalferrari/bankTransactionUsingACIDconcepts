package com.helalferrari.bankTransactionUsingACIDconcepts.dto;

public record TransferDTO(Integer debitAccountNumber, Integer creditAccountNumber, Double amount) {

}
