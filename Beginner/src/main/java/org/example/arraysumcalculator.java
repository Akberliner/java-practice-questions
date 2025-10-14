public class arraysumcalculator {
    public static void main(String[] args) {
        // Sample array
        int[] numbers = { 1, 2, 3, 4, 5 };

        // Calculate sum
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Print the result
        System.out.println("Sum of the array elements: " + sum);
        }
    }
}
