package com.fillopay.fillopay_core.transactions.Repository;
import com.fillopay.fillopay_core.transactions.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Transaction findByTransactionId(UUID transactionId);
}
