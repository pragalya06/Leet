# Write your MySQL query statement below

select round((sum(min(order_date)= min(customer_pref_delivery_date))over()/count(*)over())*100,2) as immediate_percentage from delivery group by customer_id limit 1 ;
