package com.helalferrari.bankTransactionUsingACIDconcepts.exception;

public class InvalidAccountException extends RuntimeException{
	public InvalidAccountException(String msg) {
		super(msg);
	}

}