-- Categories
INSERT INTO category (id, name) VALUES (1, 'Electronics');
INSERT INTO category (id, name) VALUES (2, 'Home Appliances');

-- Tags
INSERT INTO tag (id, name) VALUES (1, 'Featured');
INSERT INTO tag (id, name) VALUES (2, 'Discount');

-- Products
INSERT INTO product (name, price, quantity, category_id) VALUES ('iPhone 15', 4999.99, 10, 1);
INSERT INTO product (name, price, quantity, category_id) VALUES ('Microwave Oven', 999.99, 5, 2);

-- Product ↔ Tag (Many-to-Many)
INSERT INTO product_tag (product_id, tag_id) VALUES (1, 1);
INSERT INTO product_tag (product_id, tag_id) VALUES (1, 2);
INSERT INTO product_tag (product_id, tag_id) VALUES (2, 2);
