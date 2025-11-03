package com.nutech.renaldyhidayatt.simsppob.repository.transaction;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.models.transaction.Transaction;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class TransactionRepositoryImpl implements TransactionRepositoryCustom {

        @PersistenceContext
        private EntityManager em;

        @Override
        public Page<Transaction> findTransactionHistory(String email, Pageable pageable) {
                String baseQuery = """
                                    SELECT t.*
                                    FROM transactions t
                                    INNER JOIN users u ON t.user_id = u.user_id
                                    WHERE (:email IS NULL OR u.email = :email)
                                    ORDER BY t.created_on DESC
                                """;

                String countQuery = """
                                    SELECT COUNT(*)
                                    FROM transactions t
                                    INNER JOIN users u ON t.user_id = u.user_id
                                    WHERE (:email IS NULL OR u.email = :email)
                                """;

                List<Transaction> transactions = em.createNativeQuery(baseQuery, Transaction.class)
                                .setParameter("email", email)
                                .setFirstResult((int) pageable.getOffset())
                                .setMaxResults(pageable.getPageSize())
                                .getResultList();

                Long total = ((Number) em.createNativeQuery(countQuery)
                                .setParameter("email", email)
                                .getSingleResult()).longValue();

                return new PageImpl<>(transactions, pageable, total);
        }

        @Override
        public Transaction createTransaction(Transaction tx) {
                String sql = """
                                    INSERT INTO transactions
                                    (invoice_number, description, service_code, service_name, transaction_type, total_amount, created_on, user_id, service_id)
                                    VALUES (:invoiceNumber, :description, :serviceCode, :serviceName, :transactionType, :totalAmount, :createdOn, :userId, :serviceId)
                                """;

                em.createNativeQuery(sql)
                                .setParameter("invoiceNumber", tx.getInvoiceNumber())
                                .setParameter("description", tx.getDescription())
                                .setParameter("serviceCode", tx.getServiceCode())
                                .setParameter("serviceName", tx.getServiceName())
                                .setParameter("transactionType", tx.getTransactionType())
                                .setParameter("totalAmount", tx.getTotalAmount())
                                .setParameter("createdOn", tx.getCreatedOn())
                                .setParameter("userId", tx.getUser())
                                .setParameter("serviceId", tx.getService())
                                .executeUpdate();

                Transaction created = (Transaction) em.createNativeQuery(
                                "SELECT * FROM transactions WHERE invoice_number = :invoiceNumber",
                                Transaction.class)
                                .setParameter("invoiceNumber", tx.getInvoiceNumber())
                                .getSingleResult();

                return created;
        }
}
