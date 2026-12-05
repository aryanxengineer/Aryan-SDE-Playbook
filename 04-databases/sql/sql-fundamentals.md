# SQL: DBMS vs RDBMS, keys

### DBMS vs RDBMS
> DBMS is a software used to store and manage data. RDBMS is an advanced form of DBMS where data is stored in related tables and relationships are maintained using keys. MySQL, Oracle and PostgreSQL are examples of RDBMS.

**DBMS** 
- stores data
- Relationships not mandatory
- Less secure
- Normalization not necessary
- Small applications

**RDBMS**
- Stores data in tables
- Relationships supported
- More secure
- Uses normalization 
- Large applications

## SQL Keys
>> Keys help identify records and create relationships.

### Primary Key
> A primary key uniquly identifies each record in a table and it cannot contain duplicate and NULL values. Every table must have a primary key.

### Foreign Key
> A foreign key is a column that refers to the primary key of another table and is used to establish relationships between tables.

### Candidate Key
> A candidate key is a column or set of columns that uniqly identify a record. One of them is selected as a primary key. For example in a user table userId, emailId, mobile can be candidate keys.

### Super Key
> A super key is any set of attributes that uniqly identifies a row in a table. For example - EmpId, EmpId + Name, EmpId + Email etc.

### Composite Key
> A composite key is a key formed by combining two or more columns to uniquly identify a record. For example StudentId and CourseId.

# SQL: SELECT, WHERE, DISTINCT, ORDER BY, LIMIT

### SELECT
> Select is used to fetch required data from one or more columns of a table. Either we can select all columns or few columns as per need.

### WHERE
> Where acts like a filter and return only those rows that satisfy a given condition.

### DISTINCT
> Distinct returns only unique values and eliminates duplicates from the result set.

### ORDER BY
> Order by is used to sort the query results in ascending or descending order.

### LIMIT
> LIMIT is used to fetch only specified numbers of records from a result set.

# BETWEEN, IN, LIKE, IS NULL, aliases, aggregate functions

### BETWEEN
> Between is used to filter records that lie on with in a specified range, including both boundary values.

### IN
> IN operator is used to compare a value against mutliple possible values.

### LIKE
> LIKE is used for pattern matching in strings, Percentage (%) represents multiple characters and underscore (_) represents single character. 

### IS NULL
> It is used to retrieve rows where a column contains null value.

### aliases
> Alias is a temporary name assigned to a column or table to improve readability of SQL queries.

### Aggregate funcions
> Aggregation functios performs operation on a group of rows and return single summarized value.

**Some functions are**
- COUNT
- SUM
- AVG
- MIN
- MAX

# SQL: GROUP BY, HAVING, WHERE vs HAVING

### GROUP BY
> GROUP BY is used to group rows that have the same values in a particular column. It is commonly used with aggregate functions such as COUNT, SUM, AVG, MAX and MIN to perform calculations on each group separately.

```
SELECT department,
       COUNT(*)
FROM Employee
GROUP BY department;
```

### HAVING
> HAVING is used to filter grouped data after the GROUP BY operation. It is mainly used with aggregate functions like COUNT, SUM and AVG.

### WHERE vs HAVING
>WHERE is used to filter individual rows where HAVING is used to filter grouped data after GROUP BY.