CREATE VIEW protected_legal_entity AS
SELECT party_id, bin, name, legal_form FROM legal_entity
WITH CHECK OPTION;

CREATE VIEW protected_natural_person AS
 SELECT party_id, first_name, last_name FROM natural_person
 WITH CHECK OPTION;

CREATE TABLE proposals_log (
 log_id SERIAL PRIMARY KEY,
 supervisor_login VARCHAR(50),
 proposal_number VARCHAR(50)
);
CREATE OR REPLACE FUNCTION log_new_proposals()
    RETURNS TRIGGER AS $$
BEGIN
    INSERT INTO proposals_log (supervisor_login, proposal_number)
    VALUES (New.login, NEW.proposal_number);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER after_manage_insert
    AFTER INSERT ON manage
    FOR EACH ROW
EXECUTE FUNCTION log_new_proposals();



CREATE OR REPLACE FUNCTION approve_ownership_transfer(
 p_proposal_number VARCHAR,
 p_unit_id INT,
 p_old_party_id INT,
 p_new_party_id INT
)
 RETURNS VOID AS $$
BEGIN
 UPDATE proposal_for_entry
 SET status = 'Approved'
 WHERE proposal_number = p_proposal_number;
 DELETE FROM own
 WHERE cbu_id = p_unit_id
 AND party_id = p_old_party_id;
 INSERT INTO own (cbu_id, party_id)
 VALUES (p_unit_id, p_new_party_id);
END;
$$ LANGUAGE plpgsql;