public class Main {

    // Method to add two numbers
    private static int addNumbers(int num1, int num2) {
        return num1 + num2;
    }

    // Method to subtract two numbers
    private static int subtractNumbers(int num1, int num2) {
        return num1 - num2;
    }

    // Method to check if a number is odd or even
    private static void checkOddEven(int number) {
        if (number % 2 == 0) {
            System.out.printf("%d is even%n", number);
        } else {
            System.out.printf("%d is odd%n", number);
        }
    }

    // Method to calculate sum of an array (using normal for loop)
    private static int sumArray(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        return sum;
    }

    // Main method
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 5;

        // Addition
        int sum = addNumbers(num1, num2);
        System.out.printf("The addition of %d and %d is: %d%n", num1, num2, sum);

        // Subtraction
        int diff = subtractNumbers(num1, num2);
        System.out.printf("The subtraction of %d and %d is: %d%n", num1, num2, diff);

        // Odd-Even checks
        checkOddEven(num1);
        checkOddEven(num2);
        checkOddEven(sum);
        checkOddEven(diff);

        // Array sum
        int[] arr = {5, 10, 15, 20, 25};
        int total = sumArray(arr);
        System.out.printf("The sum of the array is: %d%n", total);
    }
}
