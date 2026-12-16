CREATE TABLE product(
    id UUID default gen_random_uuid() PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    description VARCHAR(150),
    price NUMERIC(10, 2) NOT NULL CHECK (price >= 0),
    inventory INTEGER NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    section_id UUID,
    store_id UUID NOT NULL,
    FOREIGN KEY (section_id) REFERENCES section(id) ON DELETE SET NULL,
    FOREIGN KEY (store_id) REFERENCES store(id) ON DELETE CASCADE

);