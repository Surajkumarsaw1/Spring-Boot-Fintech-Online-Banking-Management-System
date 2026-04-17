CREATE TABLE accounts (
    id BIGSERIAL PRIMARY KEY,
    account_number VARCHAR(20) UNIQUE NOT NULL,
    account_type VARCHAR(10) NOT NULL,
    balance DECIMAL(19, 4) DEFAULT 0.0,
    user_id BIGINT REFERENCES users(id),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE billers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    account_number VARCHAR(20) UNIQUE NOT NULL
);

INSERT INTO billers (name, account_number) VALUES 
('Utilities', 'BILL-UTIL-001'),
('Internet', 'BILL-INET-002'),
('Rent', 'BILL-RENT-003'),
('Insurance', 'BILL-INSR-004');

CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    transaction_id VARCHAR(50) UNIQUE NOT NULL,
    source_account_id BIGINT REFERENCES accounts(id),
    destination_account_id BIGINT,
    destination_account_number VARCHAR(20),
    amount DECIMAL(19, 4) NOT NULL,
    transaction_type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    description TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
