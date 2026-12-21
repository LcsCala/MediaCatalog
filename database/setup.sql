-- Execute como administrador em uma instalação nova, via psql.
CREATE USER catalogo_user;
\password catalogo_user
CREATE DATABASE catalogo_midia OWNER catalogo_user;
