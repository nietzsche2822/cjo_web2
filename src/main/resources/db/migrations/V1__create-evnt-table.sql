CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE event
(
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,

    title VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    img_url VARCHAR(100) NOT NULL,
    event_url VARCHAR(100) NOT NULL,
    Date NOT NULL,
    city VARCHAR (100) not null,
    state VARCHAR (100) NOT NULL,
    remote BOOLEAN NOT NULL

);