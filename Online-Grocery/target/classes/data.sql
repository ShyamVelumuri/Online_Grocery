-- src/main/resources/data.sql
INSERT INTO customers (id, name, email, address, phone) VALUES
 (1,'Alice','alice@example.com','1 Main St','1234567890'),
 (2,'Bob','bob@example.com','2 Park Ave','0987654321');

INSERT INTO grocery_items (id, name, category, price, quantity) VALUES
 (1,'Bananas','Fruit',0.49,100),
 (2,'Milk','Dairy',1.29,50),
 (3,'Bread','Bakery',2.49,30);