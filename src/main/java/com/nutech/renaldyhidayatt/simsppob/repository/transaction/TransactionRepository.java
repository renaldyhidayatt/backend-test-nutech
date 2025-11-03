package com.nutech.renaldyhidayatt.simsppob.repository.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.models.transaction.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, TransactionRepositoryCustom {

}
