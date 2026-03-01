--- DB SQL ----


CREATE TABLE wallets (
    id BIGSERIAL PRIMARY KEY,                          -- internal auto-increment ID
    wallet_id UUID NOT NULL UNIQUE,    -- external/public ID
    user_id BIGINT NOT NULL,                            -- reference to Auth service
    balance NUMERIC(18,2) DEFAULT 0,
    currency VARCHAR(10) DEFAULT 'USD',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,                            -- internal ID
    transaction_id UUID NOT NULL UNIQUE, -- public/external ID
    wallet_id UUID NOT NULL,                             -- links to wallets.wallet_id
    type VARCHAR(20) NOT NULL,                           -- CREDIT or DEBIT
    amount NUMERIC(18,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',               -- PENDING, COMPLETED, FAILED
    reference VARCHAR(100),                              -- optional external reference
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transaction_wallet FOREIGN KEY(wallet_id) REFERENCES wallets(wallet_id)
);

CREATE TABLE ledger (
    id BIGSERIAL PRIMARY KEY,                              -- internal ID
    ledger_id UUID NOT NULL UNIQUE,       -- public/external ID
    transaction_id UUID NOT NULL,                          -- links to transactions.transaction_id
    wallet_id UUID NOT NULL,                               -- links to wallets.wallet_id
    entry_type VARCHAR(20) NOT NULL,                       -- DEBIT or CREDIT
    amount NUMERIC(18,2) NOT NULL,
    balance_after NUMERIC(18,2) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ledger_transaction FOREIGN KEY(transaction_id) REFERENCES transactions(transaction_id),
    CONSTRAINT fk_ledger_wallet FOREIGN KEY(wallet_id) REFERENCES wallets(wallet_id)
);
