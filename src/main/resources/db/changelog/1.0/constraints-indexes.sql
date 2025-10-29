-- ==========================================================
-- Constraints
-- ==========================================================
ALTER TABLE assessment
    ADD CONSTRAINT FK_ASSESSMENT_USER FOREIGN KEY (usr_id) REFERENCES "user"(usr_id) ON DELETE CASCADE,
    ADD CONSTRAINT FK_ASSESSMENT_COMPETENCY FOREIGN KEY (cpt_id) REFERENCES competency(cpt_id) ON DELETE CASCADE;

ALTER TABLE "user"
    ADD CONSTRAINT FK_USER_TEAM FOREIGN KEY (tem_id) REFERENCES team(tem_id) ON DELETE SET NULL;

ALTER TABLE user_role
    ADD CONSTRAINT FK_USER_ROLE_USER FOREIGN KEY (usr_id) REFERENCES "user"(usr_id) ON DELETE CASCADE,
    ADD CONSTRAINT FK_USER_ROLE_ROLE FOREIGN KEY (rol_id) REFERENCES role(rol_id) ON DELETE CASCADE;

ALTER TABLE user_training
    ADD CONSTRAINT UQ_USER_TRAINING UNIQUE (usr_id, trn_id),
    ADD CONSTRAINT FK_USER_TRAINING_USER FOREIGN KEY (usr_id) REFERENCES "user"(usr_id) ON DELETE CASCADE,
    ADD CONSTRAINT FK_USER_TRAINING_TRAINING FOREIGN KEY (trn_id) REFERENCES training(trn_id) ON DELETE CASCADE;

-- ==========================================================
-- Indexes
-- ==========================================================
CREATE INDEX IDX_USER_TEM_ID ON "user" (tem_id);
CREATE INDEX IDX_ASSESSMENT_USR_ID ON assessment (usr_id);
CREATE INDEX IDX_ASSESSMENT_CPT_ID ON assessment (cpt_id);
CREATE INDEX IDX_USER_TRAINING_USR_ID ON user_training (usr_id);
CREATE INDEX IDX_USER_TRAINING_TRN_ID ON user_training (trn_id);