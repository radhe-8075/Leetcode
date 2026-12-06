# Write your MySQL query statement below

WITH RECURSIVE hierarchy AS (

    -- 1. Find CEO (Level 1)
    SELECT
        employee_id,
        employee_name,
        manager_id,
        salary,
        1 AS level
    FROM Employees
    WHERE manager_id IS NULL

    UNION ALL

    -- 2. Find employees under each manager
    SELECT
        e.employee_id,
        e.employee_name,
        e.manager_id,
        e.salary,
        h.level + 1
    FROM Employees e
    JOIN hierarchy h
        ON e.manager_id = h.employee_id
),

reporting AS (

    -- Start with every employee
    SELECT
        employee_id AS manager_id,
        employee_id,
        salary
    FROM Employees

    UNION ALL

    -- Find all direct and indirect reports
    SELECT
        r.manager_id,
        e.employee_id,
        e.salary
    FROM reporting r
    JOIN Employees e
        ON e.manager_id = r.employee_id
),

team_stats AS (

    -- Calculate team size and salary budget
    SELECT
        manager_id,
        COUNT(*) - 1 AS team_size,
        SUM(salary) AS budget
    FROM reporting
    GROUP BY manager_id
)

-- 3. Final result
SELECT
    h.employee_id,
    h.employee_name,
    h.level,
    t.team_size,
    t.budget
FROM hierarchy h
JOIN team_stats t
    ON h.employee_id = t.manager_id

ORDER BY
    h.level ASC,
    t.budget DESC,
    h.employee_name ASC;
