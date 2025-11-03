package com.nutech.renaldyhidayatt.simsppob.repository.transaction;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nutech.renaldyhidayatt.simsppob.models.transaction.Transaction;

public interface TransactionRepositoryCustom {
    Page<Transaction> findTransactionHistory(String email, Pageable pageable);

    Transaction createTransaction(Transaction tx);
}
