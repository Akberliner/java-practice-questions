class secondlargest {
    public static void main(String[] args) {
        int[] nums = {-10, -20, -20, -8, -6, -10};

        int largest = nums[0];
        int secondLargest = Integer.MIN_VALUE;

        // Step 1: Find largest
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (num > largest) {
                largest = num;
            }
        }

        // Step 2: Find second largest (must be < largest)
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest (all elements are equal).");
        } else {
            System.out.println("Largest: " + largest);
            System.out.println("Second Largest: " + secondLargest);
        }
    }
}
