package com.helalferrari.bankTransactionUsingACIDconcepts.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.helalferrari.bankTransactionUsingACIDconcepts.dto.TransferDTO;
import com.helalferrari.bankTransactionUsingACIDconcepts.exception.InvalidAccountException;
import com.helalferrari.bankTransactionUsingACIDconcepts.model.Account;
import com.helalferrari.bankTransactionUsingACIDconcepts.model.Transaction;
import com.helalferrari.bankTransactionUsingACIDconcepts.repo.AccountRepo;
import com.helalferrari.bankTransactionUsingACIDconcepts.repo.TransactionRepo;
import jakarta.transaction.Transactional;

@Service
public class TransferService implements ITransferService {

	private AccountRepo accountRepo;
	private TransactionRepo transactionRepo;

	public TransferService(AccountRepo accountRepo, TransactionRepo transactionRepo) {
		this.accountRepo = accountRepo;
		this.transactionRepo = transactionRepo;
	}

	@Override
	@Transactional()
	public Transaction transferValues(TransferDTO transferDto) {
		Account src = accountRepo.findById(transferDto.debitAccountNumber())
						.orElseThrow(()-> new InvalidAccountException("Account #"+transferDto.debitAccountNumber()+" does not exist"));
		Account dst = accountRepo.findById(transferDto.creditAccountNumber())
						.orElseThrow(()-> new InvalidAccountException("Account #"+transferDto.creditAccountNumber()+" does not exist"));

		dst.setBalance(dst.getBalance() + transferDto.amount());
		accountRepo.save(dst);

		src.setBalance(src.getBalance() - transferDto.amount());
		accountRepo.save(src);

		Transaction transaction = new Transaction();
		transaction.setDebitAccount(src);
		transaction.setCreditAccount(dst);
		transaction.setAmount(transferDto.amount());
		transaction.setTimestamp(LocalDateTime.now());
		return transactionRepo.save(transaction);
	}


}
