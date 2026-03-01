package com.fillopay.fillopay_core.wallet.Entity;

import com.fillopay.fillopay_core.ledger.Entity.Ledger;
import com.fillopay.fillopay_core.transactions.Entity.Transaction;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "wallets")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // internal auto-increment ID

    @Column(name = "wallet_id", unique = true, nullable = false, updatable = false)
    private UUID walletId = UUID.randomUUID(); // external/public UUID

    @Column(name = "user_id", nullable = false)
    private Long userId; // reference to Auth service

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(length = 10, nullable = false)
    private String currency = "USD";

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    // One Wallet can have many Transactions
    @OneToMany(mappedBy = "wallet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transaction> transactions;

    // One Wallet can have many Ledger entries
    @OneToMany(mappedBy = "wallet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Ledger> ledgers;
}