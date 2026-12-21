class Codechef {
    public static void main(String[] args) {
        // Given variables: Total storage and conversion factor
        long totalStorage = 1024000, conversionFactor = 1024;

        // Convert storage using /= 
        totalStorage /= conversionFactor;

        // Print the updated storage size
        System.out.println(totalStorage);  
    }
}