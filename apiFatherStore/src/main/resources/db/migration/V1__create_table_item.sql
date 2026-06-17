CREATE TABLE IF NOT EXISTS products(
	product_id INTEGER PRIMARY KEY,
	product_name TEXT
);

CREATE TABLE IF NOT EXISTS products_supliers (
	suplier_id INTEGER PRIMARY KEY,
	product_price NUMERIC,
	product_enterprise TEXT,
	product_label_id INTEGER,
	FOREIGN KEY(product_label_id) REFERENCES products(product_id)
);

CREATE INDEX IF NOT EXISTS idx_price ON products_supliers (product_price)
