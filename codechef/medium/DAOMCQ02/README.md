# DAOMCQ02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### DAO - MCQ

Consider the following design:

```
public interface ProductDAO {
    void addProduct(Product product);
    Product getProductById(int id);
}

```

```
public class ProductDAOImpl implements ProductDAO {

    public void addProduct(Product product) {
        // JDBC code
    }

    public Product getProductById(int id) {
        // JDBC code
        return null;
    }
}

```

What is the main purpose of `ProductDAO`?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:02:45.508Z  

```cpp
CourseService handles:

Business logic: validating course credits.
Persistence logic: database connection, SQL execution, and JDBC resource handling.

Mixing both creates tight coupling, making database changes harder to maintain and business logic harder to test independently.
```

---

[View on CodeChef](https://www.codechef.com/problems/DAOMCQ02)