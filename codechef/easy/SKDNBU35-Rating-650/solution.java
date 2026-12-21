class Codechef {
    public static void main(String[] args) {
        // Given variables: Initial stock, new stock added, and damaged units
        int initialStock = 500, newStock = 200, damagedUnits = 50, storageA, storageB, storageC;

        // Adjust stock by adding newStock and subtracting damaged units
        initialStock += newStock;
        initialStock -= damagedUnits;

        // Assign the final stock count to all storage locations using chained assignment
        storageA = storageB = storageC = initialStock;

        // Print updated stock values in all storage locations
        System.out.println(storageA);
        System.out.println(storageB);
        System.out.println(storageC);
    }
}