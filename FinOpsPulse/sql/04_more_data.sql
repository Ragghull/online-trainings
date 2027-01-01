-- Step 4: more sample data. Run it ONCE
-- It only adds new rows. Your old teams, resources and costs are not changed
USE finops;
START TRANSACTION;

-- 1 new analyst and 4 new team owners
INSERT INTO user (username, password, role) VALUES
('analyst2',     'analyst123', 'ANALYST'),
('marketowner',  'market123',  'TEAM_OWNER'),
('dataowner',    'data123',    'TEAM_OWNER'),
('mobileowner',  'mobile123',  'TEAM_OWNER'),
('supportowner', 'support123', 'TEAM_OWNER');

INSERT INTO contact (primary_contact, main_email) VALUES
('9000000011', 'marketing@example.com'),
('9000000012', 'data@example.com'),
('9000000013', 'mobile@example.com'),
('9000000014', 'support@example.com');

-- the subqueries find each id by name
INSERT INTO team (team_name, user_id, contact_id) VALUES
('Marketing',        (SELECT id FROM user WHERE username = 'marketowner'),  (SELECT MAX(id) FROM contact WHERE main_email = 'marketing@example.com')),
('Data Analytics',   (SELECT id FROM user WHERE username = 'dataowner'),    (SELECT MAX(id) FROM contact WHERE main_email = 'data@example.com')),
('Mobile App',       (SELECT id FROM user WHERE username = 'mobileowner'),  (SELECT MAX(id) FROM contact WHERE main_email = 'mobile@example.com')),
('Customer Support', (SELECT id FROM user WHERE username = 'supportowner'), (SELECT MAX(id) FROM contact WHERE main_email = 'support@example.com'));

INSERT INTO cloud_account (provider, account_name) VALUES
('GCP',   'gcp-main'),
('AWS',   'aws-mobile'),
('AZURE', 'azure-office');

SET @gcp   = (SELECT id FROM cloud_account WHERE account_name = 'gcp-main');
SET @aws   = (SELECT id FROM cloud_account WHERE account_name = 'aws-mobile');
SET @azure = (SELECT id FROM cloud_account WHERE account_name = 'azure-office');
SET @market  = (SELECT id FROM team WHERE team_name = 'Marketing');
SET @data    = (SELECT id FROM team WHERE team_name = 'Data Analytics');
SET @mobile  = (SELECT id FROM team WHERE team_name = 'Mobile App');
SET @support = (SELECT id FROM team WHERE team_name = 'Customer Support');

-- 12 new resources, 3 for each new team
INSERT INTO resource (resource_name, resource_type, cloud_account_id, team_id) VALUES
('market-website',   'VM',       @azure, @market),
('market-images',    'STORAGE',  @azure, @market),
('market-old-blog',  'VM',       @azure, @market),
('data-warehouse',   'DATABASE', @gcp,   @data),
('data-reports',     'VM',       @gcp,   @data),
('data-backup',      'STORAGE',  @gcp,   @data),
('mobile-api',       'VM',       @aws,   @mobile),
('mobile-database',  'DATABASE', @aws,   @mobile),
('mobile-test-vm',   'VM',       @aws,   @mobile),
('support-chat',     'VM',       @azure, @support),
('support-tickets',  'DATABASE', @azure, @support),
('support-files',    'STORAGE',  @azure, @support);

-- 2 days of cost for each new resource
INSERT INTO cost_record (resource_id, cost_date, amount, avg_utilisation)
SELECT r.id, d.cost_date, d.amount, d.utilisation
FROM (
    SELECT 'market-website' AS name, '2026-12-01' AS cost_date, 220 AS amount, 65 AS utilisation
    UNION ALL SELECT 'market-website',  '2026-12-02', 230, 70
    UNION ALL SELECT 'market-images',   '2026-12-01',  60, 45
    UNION ALL SELECT 'market-images',   '2026-12-02',  65, 48
    UNION ALL SELECT 'market-old-blog', '2026-12-01',  75,  3
    UNION ALL SELECT 'market-old-blog', '2026-12-02',  75,  5
    UNION ALL SELECT 'data-warehouse',  '2026-12-01', 450, 80
    UNION ALL SELECT 'data-warehouse',  '2026-12-02', 470, 84
    UNION ALL SELECT 'data-reports',    '2026-12-01', 180, 55
    UNION ALL SELECT 'data-reports',    '2026-12-02', 170, 52
    UNION ALL SELECT 'data-backup',     '2026-12-01',  40, 35
    UNION ALL SELECT 'data-backup',     '2026-12-02',  40, 33
    UNION ALL SELECT 'mobile-api',      '2026-12-01', 310, 72
    UNION ALL SELECT 'mobile-api',      '2026-12-02', 325, 76
    UNION ALL SELECT 'mobile-database', '2026-12-01', 210, 60
    UNION ALL SELECT 'mobile-database', '2026-12-02', 205, 58
    UNION ALL SELECT 'mobile-test-vm',  '2026-12-01',  95,  6
    UNION ALL SELECT 'mobile-test-vm',  '2026-12-02',  95,  8
    UNION ALL SELECT 'support-chat',    '2026-12-01', 130, 50
    UNION ALL SELECT 'support-chat',    '2026-12-02', 140, 54
    UNION ALL SELECT 'support-tickets', '2026-12-01', 160, 62
    UNION ALL SELECT 'support-tickets', '2026-12-02', 155, 60
    UNION ALL SELECT 'support-files',   '2026-12-01',  30, 28
    UNION ALL SELECT 'support-files',   '2026-12-02',  30, 30
) d
JOIN resource r ON r.resource_name = d.name;

-- budgets, all still below the 80% alert point
INSERT INTO budget (team_id, monthly_limit, threshold_pct) VALUES
(@market,  1500, 80),
(@data,    2500, 80),
(@mobile,  2000, 80),
(@support, 1200, 80);

COMMIT;

-- check: how many rows each table has now
SELECT (SELECT COUNT(*) FROM user)          AS users,
       (SELECT COUNT(*) FROM team)          AS teams,
       (SELECT COUNT(*) FROM cloud_account) AS accounts,
       (SELECT COUNT(*) FROM resource)      AS resources,
       (SELECT COUNT(*) FROM cost_record)   AS costs,
       (SELECT COUNT(*) FROM budget)        AS budgets;
