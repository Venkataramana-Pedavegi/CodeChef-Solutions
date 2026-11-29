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