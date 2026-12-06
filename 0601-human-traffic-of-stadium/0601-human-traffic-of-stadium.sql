# Write your MySQL query statement below


SELECT DISTINCT s1.*
FROM Stadium s1
JOIN Stadium s2
    ON s2.id BETWEEN s1.id - 2 AND s1.id + 2
WHERE s1.people >= 100
AND EXISTS (
    SELECT 1
    FROM Stadium a
    JOIN Stadium b
        ON b.id = a.id + 1
    JOIN Stadium c
        ON c.id = b.id + 1
    WHERE a.people >= 100
      AND b.people >= 100
      AND c.people >= 100
      AND s1.id BETWEEN a.id AND c.id
)
ORDER BY s1.visit_date ASC;

