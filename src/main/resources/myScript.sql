SELECT product_name
FROM NETOLOGY.ORDERS o
JOIN NETOLOGY.CUSTOMERS c ON o.customer_id = c.id
WHERE LOWER(c.name) = LOWER(:name);