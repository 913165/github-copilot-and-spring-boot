CREATE TABLE account (
    id BIGINT PRIMARY KEY,
    owner VARCHAR(50) NOT NULL,
    balance INT NOT NULL CHECK (balance >= 0)
);

INSERT INTO account VALUES (1, 'victor', 5000), (2, 'claire', 800);
