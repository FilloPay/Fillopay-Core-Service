package com.fillopay.fillopay_core.ledger.Entity;
import com.fillopay.fillopay_core.transactions.Entity.Transaction;
import com.fillopay.fillopay_core.wallet.Entity.Wallet;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ledger")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ledger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // internal ID

    @Column(name = "ledger_id", unique = true, nullable = false, updatable = false)
    private UUID ledgerId = UUID.randomUUID(); // public ID

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", referencedColumnName = "wallet_id")
    private Wallet wallet;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", referencedColumnName = "transaction_id")
    private Transaction transaction;

    @Column(name = "entry_type", nullable = false, length = 20)
    private String entryType; // DEBIT or CREDIT

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "balance_after", nullable = false)
    private BigDecimal balanceAfter;

    @Column
    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
