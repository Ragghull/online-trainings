-- Step 1: creates the finops database and its 9 tables
CREATE DATABASE IF NOT EXISTS finops;
USE finops;

CREATE TABLE IF NOT EXISTS user (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(100) NOT NULL,
    role       VARCHAR(20)  NOT NULL,
    is_active  BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS contact (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    primary_contact  VARCHAR(15) NOT NULL,
    main_email       VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS cloud_account (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    provider      VARCHAR(20) NOT NULL,
    account_name  VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS team (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    team_name   VARCHAR(50) NOT NULL UNIQUE,
    user_id     INT NOT NULL UNIQUE,
    contact_id  INT,
    FOREIGN KEY (user_id)    REFERENCES user(id),
    FOREIGN KEY (contact_id) REFERENCES contact(id)
);

CREATE TABLE IF NOT EXISTS resource (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    resource_name     VARCHAR(50) NOT NULL,
    resource_type     VARCHAR(20) NOT NULL,
    cloud_account_id  INT NOT NULL,
    team_id           INT,
    FOREIGN KEY (cloud_account_id) REFERENCES cloud_account(id),
    FOREIGN KEY (team_id)          REFERENCES team(id)
);


CREATE TABLE IF NOT EXISTS cost_record (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    resource_id      INT NOT NULL,
    cost_date        DATE NOT NULL,
    amount           DOUBLE NOT NULL,
    avg_utilisation  DOUBLE NOT NULL,
    FOREIGN KEY (resource_id) REFERENCES resource(id),
    UNIQUE (resource_id, cost_date)
);


CREATE TABLE IF NOT EXISTS budget (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    team_id        INT NOT NULL UNIQUE,
    monthly_limit  DOUBLE NOT NULL,
    threshold_pct  INT NOT NULL DEFAULT 80,
    FOREIGN KEY (team_id) REFERENCES team(id)
);

CREATE TABLE IF NOT EXISTS alert (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    team_id     INT NOT NULL,
    message     VARCHAR(200) NOT NULL,
    alert_date  DATE NOT NULL,
    FOREIGN KEY (team_id) REFERENCES team(id)
);

CREATE TABLE IF NOT EXISTS recommendation (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    resource_id  INT NOT NULL,
    reason       VARCHAR(200) NOT NULL,
    status       VARCHAR(20) DEFAULT 'OPEN',
    FOREIGN KEY (resource_id) REFERENCES resource(id)
);
