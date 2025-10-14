public class arrat {

    // Private method to calculate sum of an array
    private static int sumArray(int[] numbers) {
        int sum = 0;
        // Using regular for loop with index
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i]; // Add element at index i
        }
        return sum; // Return the final sum
    }

    public static void main(String[] args) {
        // Create an array
        int[] arr = {5, 10, 15, 20, 25};

        // Call the method and store result
        int total = sumArray(arr);

        // Print the result
        System.out.printf("The sum of the array is: %d%n", total);
    }
}
