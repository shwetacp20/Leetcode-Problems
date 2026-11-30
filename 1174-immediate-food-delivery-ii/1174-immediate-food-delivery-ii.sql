# Write your MySQL query statement below
WITH RankedOrders AS (
    SELECT
        customer_id,
        order_date,
        customer_pref_delivery_date,
        ROW_NUMBER() OVER (
            PARTITION BY customer_id
            ORDER BY order_date ASC, delivery_id ASC
        ) AS rn
    FROM Delivery
)
SELECT
    ROUND(
        AVG(CASE WHEN order_date = customer_pref_delivery_date THEN 100.0 ELSE 0.0 END),
        2
    ) AS immediate_percentage
FROM RankedOrders
WHERE rn = 1;