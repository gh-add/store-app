CREATE TABLE img_product(
    id UUID default gen_random_uuid() PRIMARY KEY,
    url VARCHAR(100) NOT NULL,
    position INTEGER NOT NULL,
    principal BOOLEAN NOT NULL,
    product_id UUID,
    FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE
 );