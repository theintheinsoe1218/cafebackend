-- V6: Analytics, System, and Audit Modules

CREATE TABLE sales_summary_daily (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id BIGINT NOT NULL,
    branch_id BIGINT NOT NULL,
    summary_date DATE NOT NULL,
    total_sales DECIMAL(15, 2) DEFAULT 0.00,
    total_orders INT DEFAULT 0,
    total_discounts DECIMAL(15, 2) DEFAULT 0.00,
    total_tax DECIMAL(15, 2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(branch_id, summary_date),
    FOREIGN KEY (tenant_id) REFERENCES tenant(id),
    FOREIGN KEY (branch_id) REFERENCES branch(id)
);

CREATE TABLE sales_summary_monthly (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id BIGINT NOT NULL,
    branch_id BIGINT NOT NULL,
    summary_month INT NOT NULL,
    summary_year INT NOT NULL,
    total_sales DECIMAL(15, 2) DEFAULT 0.00,
    total_orders INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(branch_id, summary_month, summary_year),
    FOREIGN KEY (tenant_id) REFERENCES tenant(id),
    FOREIGN KEY (branch_id) REFERENCES branch(id)
);

CREATE TABLE top_selling_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    branch_id BIGINT NOT NULL,
    menu_item_id BIGINT NOT NULL,
    quantity_sold INT DEFAULT 0,
    summary_date DATE NOT NULL,
    FOREIGN KEY (branch_id) REFERENCES branch(id),
    FOREIGN KEY (menu_item_id) REFERENCES menu_item(id)
);

CREATE TABLE audit_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id BIGINT NOT NULL,
    user_id BIGINT,
    action VARCHAR(255) NOT NULL,
    module VARCHAR(100),
    entity_id BIGINT,
    old_value TEXT,
    new_value TEXT,
    ip_address VARCHAR(45),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (tenant_id) REFERENCES tenant(id),
    FOREIGN KEY (user_id) REFERENCES user_account(id)
);

CREATE TABLE notification (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id BIGINT NOT NULL,
    user_id BIGINT, -- Targeted user, NULL for all
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (tenant_id) REFERENCES tenant(id),
    FOREIGN KEY (user_id) REFERENCES user_account(id)
);

CREATE TABLE settings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id BIGINT NOT NULL,
    branch_id BIGINT,
    setting_key VARCHAR(100) NOT NULL,
    setting_value TEXT,
    UNIQUE(tenant_id, branch_id, setting_key),
    FOREIGN KEY (tenant_id) REFERENCES tenant(id),
    FOREIGN KEY (branch_id) REFERENCES branch(id)
);

-- AI Prediction related (Simple structure for storing prediction results)
CREATE TABLE ai_inventory_prediction (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ingredient_id BIGINT NOT NULL,
    predicted_usage DECIMAL(10, 2),
    prediction_date DATE NOT NULL,
    confidence_score DECIMAL(5, 2),
    FOREIGN KEY (ingredient_id) REFERENCES ingredient(id)
);

-- Indexes
CREATE INDEX idx_audit_tenant ON audit_log(tenant_id);
CREATE INDEX idx_sales_date ON sales_summary_daily(summary_date);
