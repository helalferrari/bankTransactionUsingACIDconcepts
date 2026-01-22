package com.helalferrari.bankTransactionUsingACIDconcepts.service;

import com.helalferrari.bankTransactionUsingACIDconcepts.dto.TransferDTO;
import com.helalferrari.bankTransactionUsingACIDconcepts.model.Transaction;

public interface ITransferService {
	public Transaction transferValues(TransferDTO transferDto);

}
