package com.fillopay.fillopay_core.ledger.Repository;
import com.fillopay.fillopay_core.ledger.Entity.Ledger;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface LedgerRepository extends JpaRepository<Ledger, Long> {
    Ledger findByLedgerId(UUID ledgerId);
}