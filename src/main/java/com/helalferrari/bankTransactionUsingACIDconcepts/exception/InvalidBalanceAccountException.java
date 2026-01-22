package com.helalferrari.bankTransactionUsingACIDconcepts.exception;

public class InvalidBalanceAccountException extends RuntimeException{
	public InvalidBalanceAccountException(String msg) {
		super(msg);
	}

}
