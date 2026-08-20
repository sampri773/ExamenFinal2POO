-- 1. Insertion de 3 comptes dans la table Account
INSERT INTO account (id, account_type)
VALUES
    ('ACC-001', 'SAVINGS'),
    ('ACC-002', 'CHECKING'),
    ('ACC-003', 'BUSINESS');

-- 2. Insertion de 3 transactions dans la table Transaction
-- (Elles font toutes référence aux identifiants 'account_id' existants)
INSERT INTO transaction (id, created_at, transaction_type, amount, reason, account_id)
VALUES
    ('TXN-101', '2026-08-20 10:15:00+00', 'DEPOSIT', 500.00, 'Initial deposit', 'ACC-001'),
    ('TXN-102', '2026-08-20 11:30:00+00', 'WITHDRAWAL', 50.25, 'ATM Withdrawal', 'ACC-001'),
    ('TXN-103', '2026-08-20 14:00:00+00', 'TRANSFER', 1200.00, 'Vendor Payment', 'ACC-002');