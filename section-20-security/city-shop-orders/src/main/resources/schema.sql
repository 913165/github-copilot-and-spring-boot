CREATE TABLE IF NOT EXISTS customer_order (
    id BIGINT PRIMARY KEY,
    customer VARCHAR(50) NOT NULL,
    product VARCHAR(100) NOT NULL,
    price INT NOT NULL,
    address VARCHAR(200) NOT NULL
);
