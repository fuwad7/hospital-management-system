
CREATE TABLE hospitals (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(150) NOT NULL,
                           code VARCHAR(50) NOT NULL UNIQUE,
                           address TEXT,
                           phone VARCHAR(20),
                           email VARCHAR(100),
                           active BOOLEAN NOT NULL DEFAULT TRUE,
                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE branches (
                          id BIGSERIAL PRIMARY KEY,
                          hospital_id BIGINT NOT NULL REFERENCES hospitals(id),
                          name VARCHAR(150) NOT NULL,
                          code VARCHAR(50) NOT NULL,
                          address TEXT,
                          phone VARCHAR(20),
                          active BOOLEAN NOT NULL DEFAULT TRUE,
                          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          CONSTRAINT uq_branch_code UNIQUE (hospital_id, code)
);

CREATE TABLE departments (
                             id BIGSERIAL PRIMARY KEY,
                             branch_id BIGINT NOT NULL REFERENCES branches(id),
                             name VARCHAR(150) NOT NULL,
                             code VARCHAR(50) NOT NULL,
                             description TEXT,
                             active BOOLEAN NOT NULL DEFAULT TRUE,
                             created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             CONSTRAINT uq_department_code UNIQUE (branch_id, code)
);

CREATE TABLE roles (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(50) NOT NULL UNIQUE,
                       description TEXT,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       branch_id BIGINT REFERENCES branches(id),
                       full_name VARCHAR(150) NOT NULL,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       email VARCHAR(150) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       active BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_roles (
                            user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
                            PRIMARY KEY (user_id, role_id)
);
