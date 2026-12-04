package LeetCode;


import java.util.Arrays;

public class SquaresOfSortedArray {

    public static int[] sortedSquares(int[] nums) {

        // Step 1: Create a new array
        int[] result = new int[nums.length];

        // Step 2: Square every element
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[i] * nums[i];
        }

        // Step 3: Sort the squared array
        Arrays.sort(result);

        // Step 4: Return the result
        return result;
    }

    public static void main(String[] args) {

        int[] nums = {-4, -1, 0, 3, 10};

        int[] answer = sortedSquares(nums);

        System.out.println(Arrays.toString(answer));
    }
}

