-- ==========================================================
-- Table: assessment
-- ==========================================================
CREATE TABLE assessment
(
    asm_id     INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usr_id     INT       NOT NULL,
    cpt_id     INT       NOT NULL,
    asm_date   DATE      NOT NULL DEFAULT CURRENT_DATE,
    asm_level  VARCHAR(20) CHECK (asm_level IN ('BEGINNER','INTERMEDIATE','ADVANCED','EXPERT')),
    cre_date   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    upd_date   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE assessment IS 'Stores evaluations of users for specific competencies.';
COMMENT ON COLUMN assessment.asm_id IS 'Primary key of the assessment table.';
COMMENT ON COLUMN assessment.usr_id IS 'user.usr_id (evaluated user).';
COMMENT ON COLUMN assessment.cpt_id IS 'competency.cpt_id (competency).';
COMMENT ON COLUMN assessment.asm_date IS 'Date when the assessment was performed.';
COMMENT ON COLUMN assessment.asm_level IS 'Assessment level, (BEGINNER,INTERMEDIATE,ADVANCED,EXPERT).';
COMMENT ON COLUMN assessment.cre_date IS 'Creation timestamp.';
COMMENT ON COLUMN assessment.upd_date IS 'Last update timestamp.';


-- ==========================================================
-- Table: competency
-- ==========================================================
CREATE TABLE competency
(
    cpt_id   INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cpt_name VARCHAR(100) NOT NULL UNIQUE,
    cre_date TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    upd_date TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE competency IS 'List of competencies tracked within the platform.';
COMMENT ON COLUMN competency.cpt_id IS 'Primary key of the competency table.';
COMMENT ON COLUMN competency.cpt_name IS 'Name of the competency (e.g., Leadership, Java Programming).';
COMMENT ON COLUMN competency.cre_date IS 'Creation timestamp.';
COMMENT ON COLUMN competency.upd_date IS 'Last update timestamp.';


-- ==========================================================
-- Table: role
-- ==========================================================
CREATE TABLE role
(
    rol_id  INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rol_name VARCHAR(50) NOT NULL UNIQUE
);

COMMENT ON TABLE role IS 'Defines user types (COLLABORATOR, MANAGER, HR).';
COMMENT ON COLUMN role.rol_id IS 'Primary key of the role table.';
COMMENT ON COLUMN role.rol_name IS 'Role name (COLLABORATOR, MANAGER, HR).';


-- ==========================================================
-- Table: user
-- ==========================================================
CREATE TABLE "user"
(
    usr_id    INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usr_name  VARCHAR(100) NOT NULL,
    usr_email VARCHAR(150) NOT NULL UNIQUE,
    tem_id    INT          ,
    cre_date  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    upd_date  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE "user" IS 'All users registered in the SkillForge platform.';
COMMENT ON COLUMN "user".usr_id IS 'Primary key of the user table.';
COMMENT ON COLUMN "user".usr_name IS 'Name of the user.';
COMMENT ON COLUMN "user".usr_email IS 'Unique email address of the user.';
COMMENT ON COLUMN "user".tem_id IS 'team.tem_id (team).';
COMMENT ON COLUMN "user".cre_date IS 'Creation timestamp.';
COMMENT ON COLUMN "user".upd_date IS 'Last update timestamp.';


-- ==========================================================
-- Table: user_role
-- ==========================================================
CREATE TABLE user_role
(
    usr_id INT NOT NULL,
    rol_id INT NOT NULL,
    PRIMARY KEY (usr_id, rol_id)
);

COMMENT ON TABLE user_role IS 'Associative table linking users to the roles they have.';
COMMENT ON COLUMN user_role.usr_id IS 'user identifier for the association.';
COMMENT ON COLUMN user_role.rol_id IS 'role identifier for the association.';

-- ==========================================================
-- Table: team
-- ==========================================================
CREATE TABLE team
(
    tem_id   INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tem_name VARCHAR(100) NOT NULL UNIQUE,
    tem_desc TEXT
);

COMMENT ON TABLE team IS 'Represents organizational teams or departments.';
COMMENT ON COLUMN team.tem_id IS 'Primary key of the team table.';
COMMENT ON COLUMN team.tem_name IS 'Unique name of the team.';
COMMENT ON COLUMN team.tem_desc IS 'Optional description of the team’s scope or purpose.';


-- ==========================================================
-- Table: user_training
-- ==========================================================
CREATE TABLE user_training
(
    utr_id            INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usr_id            INT       NOT NULL,
    trn_id            INT       NOT NULL,
    trn_enroll_date   DATE      NOT NULL DEFAULT CURRENT_DATE,
    trn_complete_date DATE,
    status            VARCHAR(20) CHECK (status IN ('ENROLLED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED')),
    cre_date          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    upd_date          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE user_training IS 'Associative table linking users to the trainings they follow.';
COMMENT ON COLUMN user_training.usr_id IS 'Foreign key referencing user.usr_id.';
COMMENT ON COLUMN user_training.trn_id IS 'Foreign key referencing training.trn_id.';
COMMENT ON COLUMN user_training.trn_enroll_date IS 'Date when the user enrolled in the training.';
COMMENT ON COLUMN user_training.trn_complete_date IS 'Date when the training was completed (if any).';
COMMENT ON COLUMN user_training.status IS 'Current status of the user in the training (ENROLLED, IN_PROGRESS, etc.).';
COMMENT ON COLUMN user_training.cre_date IS 'Creation timestamp.';
COMMENT ON COLUMN user_training.upd_date IS 'Last update timestamp.';


-- ==========================================================
-- Table: training
-- ==========================================================
CREATE TABLE training
(
    trn_id     INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    trn_name   VARCHAR(150) NOT NULL UNIQUE,
    trn_desc   TEXT,
    start_date DATE,
    end_date   DATE
);

COMMENT ON TABLE training IS 'List of available training sessions or courses.';
COMMENT ON COLUMN training.trn_id IS 'Primary key of the training table.';
COMMENT ON COLUMN training.trn_name IS 'Name of the training or course.';
COMMENT ON COLUMN training.trn_desc IS 'Detailed description of the training content.';
COMMENT ON COLUMN training.start_date IS 'Optional start date of the training.';
COMMENT ON COLUMN training.end_date IS 'Optional end date of the training.';

