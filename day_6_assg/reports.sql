1. retail sales reporting
(i). select p.product_name,
SUM(oi.quantity * oi.price) AS revenue
FROM products p
JOIN order_items oi
ON p.id = oi.product_id
GROUP BY p.id, p.product_name
ORDER BY revenue DESC
LIMIT 5;

(ii) select DATE_FORMAT(order_date, '%Y-%m') AS month,
SUM(total_amount) AS sales_revenue
FROM orders
GROUP BY DATE_FORMAT(order_date, '%Y-%m')
ORDER BY month;

(iii) select c.name,
COUNT(o.id) AS total_orders
FROM customers c
JOIN orders o
ON c.id = o.customer_id
GROUP BY c.id, c.name
HAVING COUNT(o.id) > 3;

(iv) select c.city,
ROUND(avg(o.total_amount), 2) AS avg_basket_value
FROM customers c
JOIN orders o
ON c.id = o.customer_id
GROUP BY c.city;

(v)select o.id, o.total_amount
FROM orders o
LEFT JOIN payments p
ON o.id = p.order_id
WHERE p.order_id IS NULL;

(vi) select c.name
FROM customers c
LEFT JOIN orders o
ON c.id = o.customer_id
WHERE o.id IS NULL;

(vii) select p.category, SUM(oi.quantity * oi.price) AS category_revenue,
ROUND( SUM(oi.quantity * oi.price) * 100.0 / (SELECT SUM(quantity * price)
FROM order_items),2) AS revenue_share
FROM products p
JOIN order_items oi
ON p.id = oi.product_id
GROUP BY p.category;

(viii) select DATE(order_date) AS sales_day, SUM(total_amount) AS daily_sales
FROM orders
GROUP BY DATE(order_date)
ORDER BY daily_sales DESC
LIMIT 1;
---------------------------------
2. insurance policy reporting
(i). select policy_number,expiry_date,
DATEDIFF(expiry_date, CURDATE()) AS days_remaining
FROM policies
WHERE expiry_date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 30 DAY);

(ii) select pr.name AS product, SUM(pm.amount) AS total_premium
FROM products pr
JOIN policies p
ON pr.id = p.product_id
JOIN premiums pm
ON p.id = pm.policy_id
GROUP BY pr.id, pr.name;

(iii) SELECT c.name, COUNT(p.id) AS active_policies
FROM customers c
JOIN policies p
ON c.id = p.customer_id
WHERE p.status = 'ACTIVE'
GROUP BY c.id, c.name
HAVING COUNT(p.id) > 1;

(iv) SELECT pr.name AS product, SUM(IFNULL(cl.total_claims, 0)) AS claims,
SUM(pm.total_premium) AS premium,
ROUND( SUM(IFNULL(cl.total_claims, 0)) / SUM(pm.total_premium) * 100,2) AS claim_ratio
FROM products pr
JOIN policies p
ON pr.id = p.product_id
JOIN (SELECT policy_id, SUM(amount) AS total_premium
FROM premiums
GROUP BY policy_id) pm
ON p.id = pm.policy_id
LEFT JOIN (SELECT policy_id, SUM(claim_amount) AS total_claims
FROM claims
GROUP BY policy_id) cl
ON p.id = cl.policy_id
GROUP BY pr.id, pr.name
HAVING claim_ratio > 60;

(v) SELECT p.policy_number
FROM policies p
LEFT JOIN claims c
ON p.id = c.policy_id
WHERE c.policy_id IS NULL;

(vi) SELECT
CASE
  WHEN TIMESTAMPDIFF(YEAR, c.dob, CURDATE()) < 25
            THEN 'Young'
  WHEN TIMESTAMPDIFF(YEAR, c.dob, CURDATE()) BETWEEN 25 AND 40
            THEN 'Adult'
  ELSE 'Senior'
END AS age_band, AVG(pm.amount) AS avg_premium
FROM customers c
JOIN policies p
ON c.id = p.customer_id
JOIN premiums pm  
ON p.id = pm.policy_id
GROUP BY age_band;

(vii) SELECT DATE_FORMAT(start_date, '%Y-%m') AS month, COUNT(id) AS new_policies
FROM policies
GROUP BY DATE_FORMAT(start_date, '%Y-%m')
ORDER BY month;

(viii)SELECT a.name AS agent, SUM(pm.amount) AS total_premium
FROM agents a
JOIN policies p
ON a.id = p.agent_id
JOIN premiums pm
ON p.id = pm.policy_id
GROUP BY a.id, a.name
ORDER BY total_premium DESC
LIMIT 5;
------------------------------
3. Telecom usage and billing
(i) select p.plan_name, SUM(cr.duration) AS total_minutes
FROM plans p
JOIN call_records cr
ON p.id = cr.plan_id
GROUP BY p.id, p.plan_name;

(ii) select s.name, u.data_used, p.data_limit
FROM subscribers s
JOIN usage_records u
ON s.id = u.subscriber_id
JOIN plans p
ON s.plan_id = p.id
WHERE u.data_used > p.data_limit;

(iii) select DATE_FORMAT(invoice_date, '%Y-%m') AS month, SUM(amount) AS revenue
FROM invoices
GROUP BY DATE_FORMAT(invoice_date, '%Y-%m')
ORDER BY month;

(iv) select invoice_number, due_date, DATEDIFF(CURDATE(), due_date) AS days_overdue
FROM invoices
WHERE DATEDIFF(CURDATE(), due_date) > 15;

(v) select s.name
FROM subscribers s
LEFT JOIN usage_records u
ON s.id = u.subscriber_id
WHERE u.subscriber_id IS NULL;

(vi) select s.circle, SUM(i.amount) AS total_revenue,
COUNT(DISTINCT s.id) AS total_subscribers,
ROUND(SUM(i.amount) /COUNT(DISTINCT s.id),2) AS ARPU
FROM subscribers s
JOIN invoices i
ON s.id = i.subscriber_id
GROUP BY s.circle;

(vii) select p.plan_name, COUNT(s.id) AS total_subscribers
FROM plans p
JOIN subscribers s
ON p.id = s.plan_id
GROUP BY p.id, p.plan_name
ORDER BY total_subscribers DESC;

(viii) select s.name, SUM(u.data_used) AS total_data_used
FROM subscribers s
JOIN usage_records u
ON s.id = u.subscriber_id
GROUP BY s.id, s.name
ORDER BY total_data_used DESC
LIMIT 10;
