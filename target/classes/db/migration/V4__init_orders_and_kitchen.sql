-- V4: Orders, Kitchen, and Bill Splitting Modules

CREATE TABLE `order` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id BIGINT NOT NULL,
    branch_id BIGINT NOT NULL,
    table_id BIGINT, -- Null for Takeaway
    customer_id BIGINT,
    user_id BIGINT NOT NULL, -- The staff member who took the order
    order_type VARCHAR(50) NOT NULL, -- DINE_IN, TAKEAWAY, QR_ORDER
    status VARCHAR(50) DEFAULT 'PENDING',
    total_amount DECIMAL(10, 2) DEFAULT 0.00,
    tax_amount DECIMAL(10, 2) DEFAULT 0.00,
    discount_amount DECIMAL(10, 2) DEFAULT 0.00,
    payable_amount DECIMAL(10, 2) DEFAULT 0.00,
    is_paid BOOLEAN DEFAULT FALSE,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (tenant_id) REFERENCES tenant(id),
    FOREIGN KEY (branch_id) REFERENCES branch(id),
    FOREIGN KEY (table_id) REFERENCES cafe_table(id),
    FOREIGN KEY (customer_id) REFERENCES customer(id),
    FOREIGN KEY (user_id) REFERENCES user_account(id)
);

CREATE TABLE order_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    menu_item_id BIGINT NOT NULL,
    variant_id BIGINT,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    sub_total DECIMAL(10, 2) NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING', -- PENDING, PREPARING, READY, SERVED, CANCELLED
    notes TEXT,
    FOREIGN KEY (order_id) REFERENCES `order`(id),
    FOREIGN KEY (menu_item_id) REFERENCES menu_item(id),
    FOREIGN KEY (variant_id) REFERENCES menu_item_variant(id)
);

CREATE TABLE order_modifier (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_item_id BIGINT NOT NULL,
    modifier_id BIGINT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_item_id) REFERENCES order_item(id),
    FOREIGN KEY (modifier_id) REFERENCES menu_modifier(id)
);

CREATE TABLE order_status_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    status VARCHAR(50) NOT NULL,
    changed_by BIGINT,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reason TEXT,
    FOREIGN KEY (order_id) REFERENCES `order`(id),
    FOREIGN KEY (changed_by) REFERENCES user_account(id)
);

CREATE TABLE kitchen_station (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    branch_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL, -- e.g., Grill, Drinks, Dessert
    FOREIGN KEY (branch_id) REFERENCES branch(id)
);

CREATE TABLE kitchen_order (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    station_id BIGINT,
    status VARCHAR(50) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES `order`(id),
    FOREIGN KEY (station_id) REFERENCES kitchen_station(id)
);

CREATE TABLE kitchen_order_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    kitchen_order_id BIGINT NOT NULL,
    order_item_id BIGINT NOT NULL,
    FOREIGN KEY (kitchen_order_id) REFERENCES kitchen_order(id),
    FOREIGN KEY (order_item_id) REFERENCES order_item(id)
);

CREATE TABLE bill_split (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    split_type VARCHAR(50) NOT NULL, -- EQUAL, BY_ITEM, BY_QUANTITY
    total_parts INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES `order`(id)
);

CREATE TABLE bill_split_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    bill_split_id BIGINT NOT NULL,
    order_item_id BIGINT, -- NULL if EQUAL split
    amount DECIMAL(10, 2) NOT NULL,
    is_paid BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (bill_split_id) REFERENCES bill_split(id),
    FOREIGN KEY (order_item_id) REFERENCES order_item(id)
);

-- Indexes
CREATE INDEX idx_order_tenant ON `order`(tenant_id);
CREATE INDEX idx_order_status ON `order`(status);
CREATE INDEX idx_kitchen_status ON kitchen_order(status);
