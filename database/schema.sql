CREATE DATABASE IF NOT EXISTS ecommerce_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecommerce_db;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS cart_items;
DROP TABLE IF EXISTS cart;
DROP TABLE IF EXISTS product_images;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS user_roles;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS roles;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE roles (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_roles_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL,
    password VARCHAR(100) NOT NULL,
    enabled BIT NOT NULL DEFAULT 1,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_users_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE categories (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    description VARCHAR(500),
    PRIMARY KEY (id),
    UNIQUE KEY uk_categories_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE products (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(180) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 0,
    image_url VARCHAR(500),
    active BIT NOT NULL DEFAULT 1,
    category_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    KEY idx_products_category (category_id),
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE product_images (
    id BIGINT NOT NULL AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    view_label VARCHAR(60) NOT NULL,
    display_order INT NOT NULL,
    PRIMARY KEY (id),
    KEY idx_product_images_product (product_id),
    CONSTRAINT fk_product_images_product FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE cart (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_cart_user (user_id),
    CONSTRAINT fk_cart_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE cart_items (
    id BIGINT NOT NULL AUTO_INCREMENT,
    cart_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_cart_product (cart_id, product_id),
    KEY idx_cart_items_product (product_id),
    CONSTRAINT fk_cart_items_cart FOREIGN KEY (cart_id) REFERENCES cart (id) ON DELETE CASCADE,
    CONSTRAINT fk_cart_items_product FOREIGN KEY (product_id) REFERENCES products (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE orders (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    shipping_address VARCHAR(1000) NOT NULL,
    phone_number VARCHAR(30) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_orders_user (user_id),
    CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE order_items (
    id BIGINT NOT NULL AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (id),
    KEY idx_order_items_order (order_id),
    KEY idx_order_items_product (product_id),
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE CASCADE,
    CONSTRAINT fk_order_items_product FOREIGN KEY (product_id) REFERENCES products (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO roles (id, name) VALUES
(1, 'ROLE_ADMIN'),
(2, 'ROLE_USER');

-- Both seeded accounts use password: password
INSERT INTO users (id, full_name, email, password, enabled) VALUES
(1, 'Admin User', 'admin@shopsphere.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1),
(2, 'Jane Customer', 'jane@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1);

INSERT INTO user_roles (user_id, role_id) VALUES
(1, 1),
(1, 2),
(2, 2);

INSERT INTO categories (id, name, description) VALUES
(1, 'Electronics', 'Smart devices, audio gear, and useful accessories.'),
(2, 'Fashion', 'Everyday apparel and accessories.'),
(3, 'Home', 'Functional products for a better living space.'),
(4, 'Fitness', 'Equipment and accessories for active routines.'),
(5, 'Mobiles', 'Smartphones, chargers, earbuds, and mobile essentials.'),
(6, 'Groceries', 'Daily staples, pantry items, and household food essentials.'),
(7, 'Beauty', 'Personal care, grooming, and skincare products.'),
(8, 'Books', 'Books, notebooks, and learning material.'),
(9, 'Toys', 'Games, toys, and creative play products.');

INSERT INTO products (id, name, description, price, stock_quantity, image_url, active, category_id) VALUES
(1, 'Wireless Headphones', 'Comfortable Bluetooth headphones with long battery life and balanced sound.', 6499.00, 25, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80', 1, 1),
(2, 'Smart Watch', 'Water-resistant smart watch with health tracking, notifications, and all-day battery.', 12999.00, 18, 'https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=900&q=80', 1, 1),
(3, 'Cotton Hoodie', 'Soft midweight hoodie with a clean fit for daily wear.', 1899.00, 40, 'https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=900&q=80', 1, 2),
(4, 'Desk Lamp', 'Adjustable LED desk lamp with warm and cool light settings.', 1499.00, 32, 'https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=900&q=80', 1, 3),
(5, 'Yoga Mat', 'Non-slip mat with comfortable cushioning for yoga and floor workouts.', 899.00, 55, 'https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?auto=format&fit=crop&w=900&q=80', 1, 4),
(6, 'Ceramic Mug Set', 'Set of four stackable ceramic mugs for coffee, tea, and cocoa.', 699.00, 28, 'https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=900&q=80', 1, 3),
(7, 'Bluetooth Speaker', 'Compact waterproof speaker with rich bass, hands-free calling, and 12-hour battery life.', 2999.00, 34, 'https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?auto=format&fit=crop&w=900&q=80', 1, 1),
(8, 'Mechanical Keyboard', 'Backlit mechanical keyboard with tactile switches, metal top plate, and detachable USB-C cable.', 5499.00, 21, 'https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=900&q=80', 1, 1),
(9, 'USB-C Hub', 'Seven-in-one aluminum USB-C hub with HDMI, card reader, USB ports, and power delivery.', 1899.00, 47, 'https://images.unsplash.com/photo-1625842268584-8f3296236761?auto=format&fit=crop&w=900&q=80', 1, 1),
(10, 'Canvas Backpack', 'Durable everyday backpack with padded laptop storage, water-resistant canvas, and organizer pockets.', 2499.00, 26, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&w=900&q=80', 1, 2),
(11, 'Running Sneakers', 'Lightweight breathable sneakers designed for daily walks, gym sessions, and casual wear.', 3499.00, 38, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=900&q=80', 1, 2),
(12, 'Classic Denim Jacket', 'Timeless denim jacket with a relaxed fit, metal buttons, and sturdy cotton construction.', 2799.00, 19, 'https://images.unsplash.com/photo-1576871337622-98d48d1cf531?auto=format&fit=crop&w=900&q=80', 1, 2),
(13, 'Aroma Diffuser', 'Quiet ultrasonic diffuser with ambient lighting and automatic shutoff for bedrooms and workspaces.', 1199.00, 42, 'https://images.unsplash.com/photo-1608571423902-eed4a5ad8108?auto=format&fit=crop&w=900&q=80', 1, 3),
(14, 'Storage Basket Set', 'Set of woven storage baskets for shelves, wardrobes, linens, and daily household organization.', 999.00, 30, 'https://images.unsplash.com/photo-1600489000022-c2086d79f9d4?auto=format&fit=crop&w=900&q=80', 1, 3),
(15, 'Stainless Water Bottle', 'Insulated stainless steel bottle that keeps drinks cold or hot through long workdays.', 799.00, 64, 'https://images.unsplash.com/photo-1602143407151-7111542de6e8?auto=format&fit=crop&w=900&q=80', 1, 3),
(16, 'Adjustable Dumbbells', 'Space-saving adjustable dumbbell pair for strength training at home.', 7499.00, 14, 'https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&w=900&q=80', 1, 4),
(17, 'Resistance Bands Kit', 'Five-band training kit with handles, door anchor, ankle straps, and carry pouch.', 899.00, 58, 'https://images.unsplash.com/photo-1599058917212-d750089bc07e?auto=format&fit=crop&w=900&q=80', 1, 4),
(18, 'Foam Roller', 'High-density foam roller for mobility, recovery, warmups, and post-workout muscle care.', 799.00, 45, 'https://images.unsplash.com/photo-1591291621164-2c6367723315?auto=format&fit=crop&w=900&q=80', 1, 4),
(19, '5G Android Smartphone', 'Feature-packed 5G smartphone with AMOLED display, fast charging, and a 64MP camera system.', 21999.00, 20, 'https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=900&q=80', 1, 5),
(20, 'Wireless Earbuds', 'True wireless earbuds with active noise cancellation, touch controls, and pocket charging case.', 2499.00, 52, 'https://images.unsplash.com/photo-1606220945770-b5b6c2c55bf1?auto=format&fit=crop&w=900&q=80', 1, 5),
(21, 'Fast Charger 33W', 'Compact 33W wall charger with USB-C output and built-in protection for daily charging.', 799.00, 75, 'https://images.unsplash.com/photo-1622043227953-c546fea28a6d?auto=format&fit=crop&w=900&q=80', 1, 5),
(22, 'Basmati Rice 5 kg', 'Long-grain premium basmati rice suitable for biryani, pulao, and everyday meals.', 699.00, 85, 'https://images.unsplash.com/photo-1536304929831-ee1ca9d44906?auto=format&fit=crop&w=900&q=80', 1, 6),
(23, 'Cold Pressed Groundnut Oil', 'One-litre cold pressed groundnut oil with a rich aroma for Indian cooking.', 349.00, 60, 'https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?auto=format&fit=crop&w=900&q=80', 1, 6),
(24, 'Masala Tea Pack', 'Aromatic tea blend with cardamom, ginger, cloves, and robust Assam leaves.', 249.00, 90, 'https://images.unsplash.com/photo-1576092768241-dec231879fc3?auto=format&fit=crop&w=900&q=80', 1, 6),
(25, 'Aloe Vera Face Gel', 'Lightweight aloe vera gel for soothing hydration after sun, shaving, or daily cleansing.', 299.00, 70, 'https://images.unsplash.com/photo-1556228578-8c89e6adf883?auto=format&fit=crop&w=900&q=80', 1, 7),
(26, 'Vitamin C Serum', 'Daily brightening serum with vitamin C and hyaluronic acid for a fresh skin routine.', 649.00, 44, 'https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&w=900&q=80', 1, 7),
(27, 'Herbal Shampoo', 'Gentle herbal shampoo with amla and hibiscus extracts for regular hair care.', 399.00, 63, 'https://images.unsplash.com/photo-1626768427958-1f9e76ec1f3e?auto=format&fit=crop&w=900&q=80', 1, 7),
(28, 'Java Full Stack Handbook', 'Practical guide covering Java, Spring MVC, Hibernate, JSP, Maven, and deployment fundamentals.', 599.00, 35, 'https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80', 1, 8),
(29, 'Clean Code Notebook', 'Hardbound engineering notebook for architecture sketches, code notes, and sprint planning.', 349.00, 48, 'https://images.unsplash.com/photo-1517842645767-c639042777db?auto=format&fit=crop&w=900&q=80', 1, 8),
(30, 'STEM Building Blocks', 'Creative building block kit for problem-solving, model making, and screen-free play.', 999.00, 31, 'https://images.unsplash.com/photo-1587654780291-39c9404d746b?auto=format&fit=crop&w=900&q=80', 1, 9),
(31, 'Remote Control Car', 'Rechargeable remote control stunt car with bright colors and durable wheels.', 1499.00, 24, 'https://images.unsplash.com/photo-1594787318286-3d835c1d207f?auto=format&fit=crop&w=900&q=80', 1, 9),
(32, 'Portable Power Bank', 'Compact 20000 mAh power bank with dual USB output, fast charging, and LED battery indicator.', 1599.00, 50, 'https://images.unsplash.com/photo-1625842268584-8f3296236761?auto=format&fit=crop&w=900&q=80', 1, 1),
(33, 'Noise Cancelling Headphones', 'Over-ear wireless headphones with active noise cancellation and deep cushioned ear cups.', 8999.00, 16, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80', 1, 1),
(34, 'Linen Shirt', 'Breathable linen shirt with a relaxed summer fit and clean button-down styling.', 1299.00, 44, 'https://images.unsplash.com/photo-1598033129183-c4f50c736f10?auto=format&fit=crop&w=900&q=80', 1, 2),
(35, 'Analog Watch', 'Minimal analog wrist watch with stainless steel case and comfortable leather strap.', 2199.00, 33, 'https://images.unsplash.com/photo-1524592094714-0f0654e20314?auto=format&fit=crop&w=900&q=80', 1, 2),
(36, 'Bedsheet Set', 'Soft cotton double bedsheet set with two pillow covers and fade-resistant print.', 1499.00, 36, 'https://images.unsplash.com/photo-1583847268964-b28dc8f51f92?auto=format&fit=crop&w=900&q=80', 1, 3),
(37, 'Non-stick Cookware Set', 'Three-piece non-stick cookware set with stay-cool handles for daily Indian cooking.', 2499.00, 22, 'https://images.unsplash.com/photo-1556911220-bff31c812dba?auto=format&fit=crop&w=900&q=80', 1, 3),
(38, 'Skipping Rope', 'Adjustable speed skipping rope with foam grip handles for cardio and warmup sessions.', 399.00, 80, 'https://images.unsplash.com/photo-1434682881908-b43d0467b798?auto=format&fit=crop&w=900&q=80', 1, 4),
(39, 'Gym Gloves', 'Padded workout gloves with wrist support and breathable mesh panels.', 599.00, 46, 'https://images.unsplash.com/photo-1571019614242-c5c5dee9f50b?auto=format&fit=crop&w=900&q=80', 1, 4),
(40, 'Shockproof Phone Case', 'Clear shockproof phone case with raised edges and flexible anti-yellowing material.', 399.00, 95, 'https://images.unsplash.com/photo-1585060544812-6b45742d762f?auto=format&fit=crop&w=900&q=80', 1, 5),
(41, 'Tempered Glass Pack', 'Pack of two tempered glass screen protectors with easy alignment frame.', 299.00, 110, 'https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=900&q=80', 1, 5),
(42, 'Organic Tur Dal 1 kg', 'Protein-rich organic tur dal for dal tadka, sambar, and everyday Indian meals.', 189.00, 100, 'https://images.unsplash.com/photo-1586201375761-83865001e31c?auto=format&fit=crop&w=900&q=80', 1, 6),
(43, 'Dry Fruit Mix', 'Premium mix of almonds, cashews, raisins, and pistachios packed for healthy snacking.', 499.00, 62, 'https://images.unsplash.com/photo-1599599810769-bcde5a160d32?auto=format&fit=crop&w=900&q=80', 1, 6),
(44, 'Matte Lipstick Set', 'Set of long-stay matte lipsticks in wearable shades for daily and festive looks.', 799.00, 41, 'https://images.unsplash.com/photo-1586495777744-4413f21062fa?auto=format&fit=crop&w=900&q=80', 1, 7),
(45, 'Sunscreen SPF 50', 'Lightweight broad-spectrum SPF 50 sunscreen with non-sticky finish for everyday use.', 549.00, 68, 'https://images.unsplash.com/photo-1556229010-6c3f2c9ca5f8?auto=format&fit=crop&w=900&q=80', 1, 7),
(46, 'Spring MVC Interview Guide', 'Concise question bank and examples for Spring MVC, Hibernate, JSP, servlets, and Maven interviews.', 449.00, 40, 'https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80', 1, 8),
(47, 'Children''s Story Book Set', 'Colorful story book set with short illustrated tales for early readers.', 699.00, 29, 'https://images.unsplash.com/photo-1516979187457-637abb4f9353?auto=format&fit=crop&w=900&q=80', 1, 8),
(48, 'Board Game Family Pack', 'Family board game pack with strategy, word, and quick-play games for weekends.', 1299.00, 32, 'https://images.unsplash.com/photo-1610890716171-6b1bb98ffd09?auto=format&fit=crop&w=900&q=80', 1, 9),
(49, 'Art and Craft Kit', 'Complete craft kit with colors, papers, stickers, glue, and child-safe scissors.', 799.00, 52, 'https://images.unsplash.com/photo-1513364776144-60967b0f800f?auto=format&fit=crop&w=900&q=80', 1, 9);

INSERT INTO product_images (product_id, image_url, view_label, display_order)
SELECT id, image_url, 'Front', 0 FROM products;

INSERT INTO cart (id, user_id) VALUES
(1, 1),
(2, 2);
