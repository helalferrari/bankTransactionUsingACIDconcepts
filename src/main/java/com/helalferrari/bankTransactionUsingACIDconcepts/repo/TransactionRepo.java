package com.helalferrari.bankTransactionUsingACIDconcepts.repo;

import org.springframework.data.repository.ListCrudRepository;

import com.helalferrari.bankTransactionUsingACIDconcepts.model.Transaction;

public interface TransactionRepo extends ListCrudRepository<Transaction, Integer>{

}
