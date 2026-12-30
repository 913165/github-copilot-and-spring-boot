CREATE TABLE IF NOT EXISTS shop_order (
    number  INT PRIMARY KEY,
    product VARCHAR(100) NOT NULL,
    pieces  INT NOT NULL
);
