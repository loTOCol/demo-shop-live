CREATE TABLE member (id BIGINT PRIMARY KEY, nickname VARCHAR(60) NOT NULL);
CREATE TABLE product (id BIGINT PRIMARY KEY, name VARCHAR(80), stock INT, price INT);
CREATE TABLE orders (id BIGINT PRIMARY KEY, member_id BIGINT, phone VARCHAR(32), amount INT, coupon INT, status VARCHAR(20));
CREATE TABLE order_item (order_id BIGINT, product_id BIGINT);
