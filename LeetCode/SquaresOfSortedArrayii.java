package LeetCode;


import java.util.Arrays;

public class SquaresOfSortedArrayii {

    public static int[] sortedSquares(int[] nums) {

        int n = nums.length;

        // Create a new array to store the sorted squares
        int[] result = new int[n];

        // Initialize two pointers at the beginning and end
        int left = 0;
        int right = n - 1;

        int index = n - 1;

        //  Compare squares until both pointers cross
        while (left <= right) {

            int leftSquare = nums[left] * nums[left];

            int rightSquare = nums[right] * nums[right];


            //Place the larger square at the current result index
            if (leftSquare > rightSquare) {

                result[index] = leftSquare;
                left++; //  Move the left pointer forward

            } else {

                result[index] = rightSquare;
                right--;  // Move the right pointer backward
            }

            // Move to the previous position in the result array
            index--;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {-4, -1, 0, 3, 10};

        int[] answer = sortedSquares(nums);

        System.out.println(Arrays.toString(answer));
    }
}

