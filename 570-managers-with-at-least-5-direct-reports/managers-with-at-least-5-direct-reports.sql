# Write your MySQL query statement below
select e2.name
from employee e1 join employee e2 on e2.id = e1.managerid
group by e1.managerid 
having count(e1.managerid) >= 5;