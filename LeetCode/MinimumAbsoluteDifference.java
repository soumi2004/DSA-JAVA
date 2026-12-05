package LeetCode;


import java.util.*;

public class MinimumAbsoluteDifference {

    public static List<List<Integer>> minimumAbsDifference(int[] arr) {

        // Step 1: Sort the array
        Arrays.sort(arr);

         // Step 2: Find minimum difference
        int minDiff = Integer.MAX_VALUE; // assume that minimum difference is very large , we update it when find smaller differnce

        for (int i = 0; i < arr.length - 1; i++) {
            int diff = arr[i + 1] - arr[i];
            minDiff = Math.min(minDiff, diff);
        }

          // Step 3: Store all pairs with minimum difference
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < arr.length - 1; i++) {
            int diff = arr[i + 1] - arr[i];

            if (diff == minDiff) {
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {4, 2, 1, 3};

        System.out.println(minimumAbsDifference(arr));
    }
}

