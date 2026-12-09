# Write your MySQL query statement below
select user_id,concat(upper(substring(trim(name),1,1)),lower(substring(trim(name),2))) name from users order by user_id;