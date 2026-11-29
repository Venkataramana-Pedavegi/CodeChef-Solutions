# JDBCAPILAB06

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Integrated Inventory Database Manager

You are implementing an inventory management system using  **JDBC**.

The application stores product records and must support:

- CRUD operations
- Batch insertion
- Transaction-based stock transfer
- Proper JDBC resource management

Each product contains:

- id
- name
- price
- quantity

The database table must have the following structure:

```
CREATE TABLE products (
    id INTEGER PRIMARY KEY,
    name TEXT,
    price REAL,
    quantity INTEGER
);

```

 **Task** 

Complete the given Java program by implementing the following methods:

- createTable(Connection con) Create the products table using Statement.
- addProduct(Connection con, Product product) Insert a product using PreparedStatement.
- getProduct(Connection con, int id) Retrieve a product by ID using ResultSet. Return null if the product does not exist.
- updatePrice(Connection con, int id, double price) Update the price of the specified product. Return the number of affected rows.
- deleteProduct(Connection con, int id) Delete the specified product. Return the number of affected rows.
- addProductsBatch(Connection con, List<Product> products) Insert multiple products using JDBC batch processing. Use addBatch() for each product. Execute the batch using a single executeBatch() call. Return the resulting int[].
- transferStock(Connection con, int fromId, int toId, int quantity) Transfer stock from one product to another. Both stock updates must execute as a single transaction. Disable auto-commit before starting the transaction. Commit when both updates succeed. Roll back if either product does not exist or the source product has insufficient stock. Return true for a successful transfer and false otherwise.

 **Mandatory Implementation Requirements** 

Your solution must:

- Use Statement to create the table.
- Use PreparedStatement for CRUD operations.
- Use parameter binding.
- Use ResultSet to retrieve product data.
- Use addBatch() and executeBatch() for bulk insertion.
- Use setAutoCommit(false) for stock transfer.
- Use commit() when the transfer succeeds.
- Use rollback() when the transfer fails.
- Restore auto-commit after the transaction.
- Use try-with-resources for JDBC statements and result sets.
- Not execute batch inserts individually using executeUpdate().
### Expected Output

```
Products inserted successfully.
Retrieved: 1 Laptop 50000.0 10
Updated rows: 1
Batch results: [1, 1]
Stock transfer successful: true
Laptop stock: 7
Mouse stock: 8
Deleted rows: 1

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:00:52.600Z  

```cpp
                new Product(4, "Monitor", 12000, 4)
            );
            int[] results = addProductsBatch(con, batch);
            System.out.println("Batch results: " + Arrays.toString(results));

            // Transfer stock
            boolean transferred = transferStock(con, 1, 2, 3);
            System.out.println("Stock transfer successful: " + transferred);

            // Verify stock quantities
            Product source = getProduct(con, 1);
            Product target = getProduct(con, 2);
            System.out.println("Laptop stock: " + source.quantity);
            System.out.println("Mouse stock: " + target.quantity);

            // Delete a product
            int deleted = deleteProduct(con, 4);
            System.out.println("Deleted rows: " + deleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB06)