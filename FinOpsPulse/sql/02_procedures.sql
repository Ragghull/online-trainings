USE finops;

DROP PROCEDURE IF EXISTS login;

DELIMITER $$
CREATE PROCEDURE login(
    IN  p_username VARCHAR(50),
    IN  p_password VARCHAR(100),
    OUT p_role     VARCHAR(20)
)
BEGIN
    DECLARE v_role VARCHAR(20);

    SELECT role INTO v_role
    FROM user
    WHERE username = p_username
      AND password = p_password
      AND is_active = 1;

    IF v_role IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Invalid credentials';
    END IF;

    SET p_role = v_role;
END $$
DELIMITER ;

-- to save an alert when a team crosses its budget threshold
DROP PROCEDURE IF EXISTS check_budget;
DELIMITER $$
CREATE PROCEDURE check_budget(IN p_resource_id INT, IN p_cost_date DATE)
BEGIN
    DECLARE v_team_id INT;
    DECLARE v_limit DOUBLE;
    DECLARE v_threshold INT;
    DECLARE v_spent DOUBLE;

    SELECT team_id INTO v_team_id FROM resource WHERE id = p_resource_id;
    SELECT monthly_limit, threshold_pct INTO v_limit, v_threshold FROM budget WHERE team_id = v_team_id;
    SELECT SUM(c.amount) INTO v_spent
    FROM cost_record c JOIN resource r ON c.resource_id = r.id
    WHERE r.team_id = v_team_id
      AND MONTH(c.cost_date) = MONTH(p_cost_date) AND YEAR(c.cost_date) = YEAR(p_cost_date);

    IF v_spent >= v_limit * v_threshold / 100 THEN
        INSERT INTO alert(team_id, message, alert_date)
        VALUES (v_team_id, CONCAT('Spent ', v_spent, ' of budget ', v_limit), p_cost_date);
    END IF;
END $$
DELIMITER ;
