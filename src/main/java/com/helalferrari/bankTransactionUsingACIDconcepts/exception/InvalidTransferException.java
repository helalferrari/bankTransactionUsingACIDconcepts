package com.helalferrari.bankTransactionUsingACIDconcepts.exception;

public class InvalidTransferException extends RuntimeException{
	public InvalidTransferException(String msg) {
		super(msg);
	}

}
