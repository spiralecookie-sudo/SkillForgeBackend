-- ==========================================================
-- Grants
-- ==========================================================
-- File: 004-grants.sql
-- Purpose: set privileges for application user

-- Autoriser l'accès au schéma
GRANT USAGE ON SCHEMA skillforge TO skillforge_dbuser;

-- Droits sur toutes les tables existantes
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA skillforge TO skillforge_dbuser;

-- Droits sur les séquences (indispensable pour les IDENTITY / SERIAL)
GRANT USAGE, SELECT, UPDATE ON ALL SEQUENCES IN SCHEMA skillforge TO skillforge_dbuser;

-- Droits par défaut pour les futures tables
ALTER DEFAULT PRIVILEGES IN SCHEMA skillforge
    GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO skillforge_dbuser;

-- Droits par défaut pour les futures séquences
ALTER DEFAULT PRIVILEGES IN SCHEMA skillforge
    GRANT USAGE, SELECT, UPDATE ON SEQUENCES TO skillforge_dbuser;

