CREATE TABLE members
(
    id UUID PRIMARY KEY,

    member_number VARCHAR(50) NOT NULL UNIQUE,

    first_name VARCHAR(100) NOT NULL,

    middle_name VARCHAR(100),

    last_name VARCHAR(100) NOT NULL,

    phone VARCHAR(50),

    email VARCHAR(255),

    date_of_birth DATE,

    occupation VARCHAR(255),

    address VARCHAR(500),

    joined_date DATE,

    born_again BOOLEAN,

    baptized BOOLEAN,

    worker BOOLEAN,

    gender VARCHAR(20),

    marital_status VARCHAR(30),

    membership_status VARCHAR(30),

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);