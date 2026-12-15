package LeetCode;


import java.util.Arrays;

public class LargestNumber {

    public static String largestNumber(int[] nums) {

        // Convert integers into strings
        String[] arr = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }

        // compare two combinations
        Arrays.sort(arr, (a, b) ->  // sort the array -> takes two element for comparison (a,b) -> create two combinations (a+b) and (b+a) ->
        // compatre two strings
            (b + a).compareTo(a + b)
        );

        // Handle all zeros
        if (arr[0].equals("0")) {
            return "0";
        }

        // Combine all elements
        StringBuilder result = new StringBuilder();

        for (String s : arr) {
            result.append(s);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        int[] nums = {3, 30, 34, 5, 9};

        System.out.println(largestNumber(nums));
    }
}
