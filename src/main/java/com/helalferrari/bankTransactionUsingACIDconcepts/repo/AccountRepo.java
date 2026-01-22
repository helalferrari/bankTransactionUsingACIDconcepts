package com.helalferrari.bankTransactionUsingACIDconcepts.repo;

import org.springframework.data.repository.ListCrudRepository;

import com.helalferrari.bankTransactionUsingACIDconcepts.model.Account;

public interface AccountRepo extends ListCrudRepository<Account, Integer>{
	

}
