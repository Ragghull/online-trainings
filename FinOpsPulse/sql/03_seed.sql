-- Step 3: sample data. Run it ONCE, only on a new empty database
USE finops;

INSERT INTO user (username, password, role) VALUES
('raghul',      '123456',    'ANALYST'),
('payowner',    'pay123',    'TEAM_OWNER'),
('searchowner', 'search123', 'TEAM_OWNER');

INSERT INTO contact (primary_contact, main_email) VALUES
('9000000001', 'payments@example.com'),
('9000000002', 'search@example.com');

INSERT INTO team (team_name, user_id, contact_id) VALUES
('Payments', 2, 1),
('Search',   3, 2);

INSERT INTO cloud_account (provider, account_name) VALUES
('AWS',   'aws-production'),
('AZURE', 'azure-testing');

-- team_id is the tag: 1 = Payments, 2 = Search, NULL = untagged
INSERT INTO resource (resource_name, resource_type, cloud_account_id, team_id) VALUES
('pay-server',    'VM',       1, 1),
('pay-database',  'DATABASE', 1, 1),
('pay-old-vm',    'VM',       2, 1),
('search-server', 'VM',       1, 2),
('search-files',  'STORAGE',  1, 2),
('search-idle',   'VM',       2, 2),
('unknown-vm',    'VM',       1, NULL),
('unknown-disk',  'STORAGE',  2, NULL);

INSERT INTO cost_record (resource_id, cost_date, amount, avg_utilisation) VALUES
(1, '2026-12-01', 400, 60),
(2, '2026-12-01', 200, 55),
(3, '2026-12-01', 100, 5),
(4, '2026-12-01', 300, 50),
(6, '2026-12-01', 90,  8),
(7, '2026-12-01', 120, 4);

INSERT INTO budget (team_id, monthly_limit, threshold_pct) VALUES
(1, 1000, 80),
(2, 2000, 80);
