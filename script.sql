CREATE TABLE salesman(
    salesman_id SERIAL PRIMARY KEY,
    name VARCHAR(30),
    city VARCHAR(15),
    commission DECIMAL(5,2)
);

CREATE TABLE customer(
    customer_id SERIAL PRIMARY KEY,
    cust_name VARCHAR(30),
    city VARCHAR(15),
    grade INTEGER,
    salesman_id INTEGER,
    
    CONSTRAINT fk_customer_salesman
    FOREIGN KEY (salesman_id)
    REFERENCES salesman(salesman_id)
);

CREATE TABLE orders(
    ord_no SERIAL PRIMARY KEY,
    purch_amt DECIMAL(8,2),
    ord_date DATE,
    customer_id INTEGER,
    salesman_id INTEGER,

    CONSTRAINT fk_order_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(customer_id),

    CONSTRAINT fk_order_salesman
    FOREIGN KEY (salesman_id)
    REFERENCES salesman(salesman_id)
);

INSERT INTO salesman(name, city, commission)
VALUES
('Lucas', 'Osasco', 10.50),
('Kaueh', 'Barueri', 8.00);

INSERT INTO customer(cust_name, city, grade, salesman_id)
VALUES
('Empresa A', 'Santos', 100, 1),
('Empresa B', 'Praia Grande', 200, 2);

INSERT INTO orders(purch_amt, ord_date, customer_id, salesman_id)
VALUES
(1500.00, CURRENT_DATE, 1, 1),
(2500.00, CURRENT_DATE, 2, 2);

select * from salesman;
select * from customer;
select * from orders;