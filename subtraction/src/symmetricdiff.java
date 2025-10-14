import java.util.*;

public class symmetricdiff {

    // Function to find symmetric difference of two sets
    private static Set<Integer> symmetricDifference(Set<Integer> set1, Set<Integer> set2) {
        Set<Integer> result = new HashSet<>(set1);

        // remove common elements
        result.removeAll(set2);

        Set<Integer> temp = new HashSet<>(set2);
        temp.removeAll(set1);

        // add remaining elements from set2
        result.addAll(temp);

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for first set
        System.out.println("Enter elements of first set (space separated):");
        String[] input1 = sc.nextLine().split(" ");
        Set<Integer> set1 = new HashSet<>();
        for (String s : input1) {
            set1.add(Integer.parseInt(s));
        }

        // Input for second set
        System.out.println("Enter elements of second set (space separated):");
        String[] input2 = sc.nextLine().split(" ");
        Set<Integer> set2 = new HashSet<>();
        for (String s : input2) {
            set2.add(Integer.parseInt(s));
        }

        // Find symmetric difference
        Set<Integer> result = symmetricDifference(set1, set2);

        System.out.println("Symmetric Difference: " + result);

        sc.close();
    }
}
