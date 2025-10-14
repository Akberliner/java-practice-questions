public class linearsearch {

    public static void main(String[] args) {
        int[] nums = {10, -20, 2, 30};
        System.out.println(linearsearch.lnsearch(nums, 2));
        System.out.println(linearsearch.lnsearch(nums, 40));
    }
        private static int lnsearch ( int[] arr, int target){
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) {
                    return i;
                }
            }
            return -1;
        }

}
