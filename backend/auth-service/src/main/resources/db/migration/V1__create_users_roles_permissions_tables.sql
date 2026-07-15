CREATE TABLE permissions
(
    id UUID PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE roles
(
    id UUID PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE role_permissions
(
    role_id UUID NOT NULL,
    permission_id UUID NOT NULL,

    PRIMARY KEY(role_id, permission_id)
);

CREATE TABLE users
(
    id UUID PRIMARY KEY,

    first_name VARCHAR(100),

    last_name VARCHAR(100),

    email VARCHAR(255) UNIQUE NOT NULL,

    password VARCHAR(255) NOT NULL,

    enabled BOOLEAN DEFAULT TRUE,

    account_locked BOOLEAN DEFAULT FALSE,

    account_expired BOOLEAN DEFAULT FALSE,

    credentials_expired BOOLEAN DEFAULT FALSE
);

CREATE TABLE user_roles
(
    user_id UUID NOT NULL,

    role_id UUID NOT NULL,

    PRIMARY KEY(user_id, role_id)
);

CREATE TABLE refresh_tokens
(
    id UUID PRIMARY KEY,

    token TEXT NOT NULL,

    expiry_date TIMESTAMP NOT NULL,

    revoked BOOLEAN DEFAULT FALSE,

    user_id UUID NOT NULL
);