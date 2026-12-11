# SQL JOINS: INNER and LEFT JOIN

### INNER JOIN
> INNER JOIN returns only common matching records from both tables.

```sql
SELECT
    e.name AS employee_name,
    d.department AS employee_department
FROM employees e
INNER JOIN departments d
ON e.employeeId == d.employeeId;
```

### LEFT JOIN
> LEFT JOIN returns all records from the left table and matching records from the right table. If no match exists, NULL values are returned.

```sql
SELECT e.Name,
       d.Department
FROM Employee e
LEFT JOIN Department d
ON e.EmpID = d.EmpID;
```

### INNER JOIN vs LEFT JOIN
**INNER JOIN**
- Only matching rows
- Non-matcing rows removed
- Returns common data
- Missing data not shown

**LEFT JOIN**
- All rows from left table
- Non-matching rows kept
- Returns complete left table data
- Missing data shown as NULL

#### How do you find employees who don't have a department?
```sql
SELECT e.employeeName
FROM employees e
LEFT JOIN departments d
ON e.empId == d.empId
WHERE d.department IS NULL;
```

### RIGHT JOIN
> RIGHT JOIN returns all records from the right table and matching records from the left table. If no match exists, NULL values are returned for columns of the left table.

```SQL
SELECT *
FROM Employee e
RIGHT JOIN Department d
ON e.dept_id = d.dept_id;
```

### FULL JOIN
> FULL JOIN returns all matched and unmatched records from both tables. Where no match exists, NULL values are returned.

```sql
SELECT *
FROM Employee e
FULL JOIN Department d
ON e.dept_id = d.dept_id;
```

### SELF JOIN
> SELF JOIN is a join where a table is joined with itself using aliases. It is commonly used to represent hierarchical relationships such as employee-manager structures.

```SQL
SELECT
e.name AS Employee,
m.name AS Manager
FROM Employee e
LEFT JOIN Employee m
ON e.manager_id = m.id;
```

### CROSS JOIN
> CROSS JOIN returns the Cartesian product of two tables, meaning every row from the first table is combined with every row from the second table.

```sql
SELECT *
FROM A
CROSS JOIN B;
```