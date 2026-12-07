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