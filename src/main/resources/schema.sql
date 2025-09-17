CREATE TABLE IF NOT EXISTS NETOLOGY.CUSTOMERS
(
	id BIGSERIAL PRIMARY KEY,

	name VARCHAR(30) NOT NULL,
	surname VARCHAR(30) NOT NULL,
	age SMALLINT NOT NULL,
	phone_number VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS NETOLOGY.ORDERS
(
	id BIGSERIAL PRIMARY KEY,

	date VARCHAR(30) NOT NULL,
	customer_id BIGINT NOT NULL,
	product_name VARCHAR(100) NOT NULL,
	amount INT NOT NULL,

	FOREIGN KEY (customer_id) REFERENCES NETOLOGY.CUSTOMERS(id)
);

INSERT INTO NETOLOGY.CUSTOMERS
	(name, surname, age, phone_number)
VALUES
	('Ivan', 'Ivanov', 30, '111111111111'),
	('Alexey', 'Petrov', 25, '222222222222'),
	('ALEXEY', 'Olegov', 27, '333333333333'),
	('Roman', 'Romanov', 40, '444444444444');

INSERT INTO NETOLOGY.ORDERS
   	(date, customer_id, product_name, amount)
VALUES
   	('01.09.2025', 1, 'Banana', 5),
   	('02.09.2025', 1, 'Orange', 10),
   	('03.09.2025', 2, 'Apple', 15),
   	('04.09.2025', 4, 'Lemon', 20);
