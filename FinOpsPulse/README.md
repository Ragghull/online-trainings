# FinOpsPulse

A console application for cloud cost optimisation (FinOps), built with Java, JDBC and MySQL.

## The problem

Cloud bills grow because costs are not linked to teams and idle resources keep running.
FinOpsPulse links every cost to a team, warns when a budget threshold is crossed, and finds resources that are hardly used.

## Who uses it

| Role | What they can do |
|---|---|
| FinOps Analyst | Manage accounts, resources, costs and budgets for all teams, and create recommendations |
| Team Owner | See the alerts and recommendations of their own team only, and update a recommendation |

Team Owners sign up in the app. The Analyst is added in the database.

## Features

| Ref | Feature | Menu | Flow |
|---|---|---|---|
| FR1 | Register accounts and resources, tag resources to a team | Analyst 1 to 4 | AnalystController -> AnalystDao -> AnalystRepository |
| FR2 | Add a daily cost with average utilisation | Analyst 5 | Same path, then calls `check_budget` |
| FR3 | Total cost of each team (untagged costs are UNALLOCATED) | Analyst 6 | Same path |
| FR4 | Set a team budget and view alerts | Analyst 7, 8 and Team Owner 1 | Alerts are saved by `check_budget` |
| FR5 | Recommendations for resources below 20% average utilisation | Analyst 9, 10 and Team Owner 2, 3 | Status: OPEN, DONE or IGNORED |

## Project structure

```
src/com
  main         starts the application
  controller   menus, input and output
  dao          interfaces
  dao/impl     validation
  repository   all SQL and JDBC code
  model        one class for each table
  dto          records for the screens
  enums        user roles
  exception    custom exceptions
  utility      database connection
test           JUnit tests
sql            database scripts
```

## Database

9 tables: `user`, `contact`, `team`, `cloud_account`, `resource`, `cost_record`, `budget`, `alert`, `recommendation`

2 stored procedures:

- `login` checks the username and password and gives back the role
- `check_budget` saves an alert when a team's cost for the month reaches its threshold

## How to run

You need Java 25, MySQL 8 and the MySQL Connector/J jar.

1. Run these scripts in MySQL Workbench, in this order:
   1. `sql/01_schema.sql`
   2. `sql/02_procedures.sql`
   3. `sql/03_seed.sql` (sample data, run it once on a new database)
2. Open the project in IntelliJ and add the MySQL Connector/J jar as a library.
3. Check the MySQL username and password in `src/com/utility/DBConnection.java`.
4. Run `src/com/main/FinOpsApp.java`.

### Sample logins

| Role | Username | Password |
|---|---|---|
| Analyst | raghul | 123456 |
| Team Owner (Payments) | payowner | pay123 |
| Team Owner (Search) | searchowner | search123 |

## Tests

Run `AnalystDaoImplTest` and `CloudAccountTest` in the `test` folder. They check the validation rules and do not need the database.

## Known limitations

- Passwords are stored as plain text. A real system would hash them.
- After the threshold is crossed, every new cost that month adds another alert.
- A resource gets only one recommendation.
