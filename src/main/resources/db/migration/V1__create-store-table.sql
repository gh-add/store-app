CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE store(
    id UUID default gen_random_uuid() PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    slug VARCHAR(40) NOT NULL UNIQUE
);