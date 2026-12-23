-- Synthetic fixture only, not automatically applied.
CREATE TABLE demo_payment_audit (id BIGINT PRIMARY KEY, member_id BIGINT, amount INT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
