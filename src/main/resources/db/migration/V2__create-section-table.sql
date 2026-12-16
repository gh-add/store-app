CREATE TABLE section(
    id UUID default gen_random_uuid() PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    slug VARCHAR(20) NOT NULL,
    store_id UUID NOT NULL,
    FOREIGN KEY (store_id) REFERENCES store(id) ON DELETE CASCADE
);