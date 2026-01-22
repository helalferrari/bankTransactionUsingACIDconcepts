package com.helalferrari.bankTransactionUsingACIDconcepts.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.helalferrari.bankTransactionUsingACIDconcepts.dto.ErrorDTO;
import com.helalferrari.bankTransactionUsingACIDconcepts.exception.InvalidAccountException;
import com.helalferrari.bankTransactionUsingACIDconcepts.exception.InvalidBalanceAccountException;
import com.helalferrari.bankTransactionUsingACIDconcepts.exception.InvalidTransferException;

@ControllerAdvice
public class TransactionExceptionHandler {
	
	@ExceptionHandler(InvalidAccountException.class)
	public ResponseEntity<ErrorDTO> handleInvalidAccount(InvalidAccountException ex){
		return ResponseEntity.status(404).body(new ErrorDTO(ex.getMessage()));
	}
	
	@ExceptionHandler(InvalidBalanceAccountException.class)
	public ResponseEntity<ErrorDTO> handleInvalidBalance(InvalidBalanceAccountException ex){
		return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
	}
	
	@ExceptionHandler(InvalidTransferException.class)
	public ResponseEntity<ErrorDTO> handleInvalidTransfer(InvalidTransferException ex){
		return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
	}
	

}
