CREATE TABLE cart(
    id UUID default gen_random_uuid() PRIMARY KEY,
    sessionID VARCHAR(100),
    store_id UUID NOT NULL,
    FOREIGN KEY(store_id) REFERENCES store(id) ON DELETE CASCADE
);