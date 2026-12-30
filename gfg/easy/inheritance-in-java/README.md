# Inheritance in OOP

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Implement the classes **Employee** and **SalesEmployee** to demonstrate inheritance.

- Employee contains attributes id (int) and salary (int), initialized via constructor Employee(id, salary).
- SalesEmployee inherits from Employee, contains an attribute sales (int), and its constructor SalesEmployee(id, salary, sales) invokes Employee's constructor to initialize inherited fields and sets sales.

 **Note:** The driver code handles instantiation and output printing.

 **Examples:** 

```
Input: id = 14, salary = 30000, sales = 20
Output: 
14 30000
14 30000 20
Explanation: Employee has id 14 and salary 30000. SalesEmployee inherits id and salary and has sales 20.
``` ```
Input: id = 101, salary = 50000, sales = 0
Output:
101 50000
101 50000 0
Explanation: Employee has id 101 and salary 50000. SalesEmployee inherits id and salary and has sales 0.
```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T08:57:05.714Z  

```java
class Employee {
    int id;
    int salary;

    Employee(int id, int salary) {
        this.id = id;
        this.salary = salary;
    }
}

class SalesEmployee extends Employee {
    int sales;

    SalesEmployee(int id, int salary, int sales) {
        super(id, salary);
        this.sales = sales;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/inheritance-in-java/1)