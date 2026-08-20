-- Création de la table Account
CREATE TABLE account (
                         id VARCHAR(255) PRIMARY KEY,
                         account_type VARCHAR(50) NOT NULL
);

-- Création de la table Transaction
CREATE TABLE transaction (
                             id VARCHAR(255) PRIMARY KEY,
                             created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                             transaction_type VARCHAR(50) NOT NULL,
                             amount DECIMAL(15, 2) NOT NULL,
                             reason TEXT,
                             account_id VARCHAR(255) NOT NULL,
                             CONSTRAINT fk_transaction_account FOREIGN KEY (account_id) REFERENCES account(id) ON DELETE CASCADE
);