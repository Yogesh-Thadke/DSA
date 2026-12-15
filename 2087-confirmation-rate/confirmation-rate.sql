# Write your MySQL query statement below
SELECT user_id, COALESCE(ROUND(total_confirms/total_requests, 2), 0)AS confirmation_rate
FROM(
    SELECT s.user_id, 
        SUM(CASE 
            when c.action = 'confirmed' then 1
            else 0
            end
        ) AS total_confirms,
        COUNT(action) AS total_requests
    FROM Signups s
    LEFT join Confirmations c
    ON s.user_id = c.user_id
    GROUP BY s.user_id
)t
