CREATE TABLE cart_item(
    id UUID default gen_random_uuid() PRIMARY KEY,
    quantity INTEGER NOT NULL,
    cart_id UUID NOT NULL,
    product_id UUID NOT NULL,
    FOREIGN KEY(cart_id) REFERENCES cart(id) ON DELETE CASCADE,
    FOREIGN KEY(product_id) REFERENCES product(id) ON DELETE SET NULL
);