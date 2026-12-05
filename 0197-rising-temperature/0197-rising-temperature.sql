# Write your MySQL query statement below
select today.id from Weather today
cross join Weather yesterday
where datediff(today.recordDate,yesterday.recordDate)=1 && today.temperature>yesterday.temperature;