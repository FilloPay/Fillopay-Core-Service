package com.fillopay.fillopay_core.transactions.Entity;
import com.fillopay.fillopay_core.ledger.Entity.Ledger;
import com.fillopay.fillopay_core.wallet.Entity.Wallet;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // internal ID

    @Column(name = "transaction_id", unique = true, nullable = false, updatable = false)
    private UUID transactionId = UUID.randomUUID(); // public ID

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", referencedColumnName = "wallet_id")
    private Wallet wallet;

    @Column(nullable = false, length = 20)
    private String type; // CREDIT or DEBIT

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false, length = 20)
    private String status = "PENDING"; // PENDING, COMPLETED, FAILED

    @Column(length = 100)
    private String reference; // optional external reference

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    // One Transaction can have one Ledger entry (or many if partial)
    @OneToOne(mappedBy = "transaction", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Ledger ledger;
}
