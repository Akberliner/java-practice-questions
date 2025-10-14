class arraysum {
    public static void main(String[] args) {
        // Sample array
        int[] numbers = { 1, 2, 3, 4, 5 };

        // Calculate sum
        int sum = calculateSum(numbers);

        // Print the result
        System.out.println("Sum of the array elements: " + sum);
    }

    public static int calculateSum(int[] arr) {
        int sum = 0;

        // Iterate through the array and add each element to the sum
        for (int num : arr) {
            sum += num;
        }

        return sum;
    }
}
