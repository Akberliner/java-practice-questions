public class FindMinMax {
        public static void main(String[] args) {
            int[] nums = {2, 7, 11, 15, -3, 20, -100};

            int max = nums[0];
            int min = nums[0];

            for (int i = 1; i < nums.length; i++) {
                if (nums[i] > max) {
                    max = nums[i];
                }
                if (nums[i] < min) {
                    min = nums[i];
                }
            }

            System.out.println("Maximum: " + max);
            System.out.println("Minimum: " + min);
        }
    }


