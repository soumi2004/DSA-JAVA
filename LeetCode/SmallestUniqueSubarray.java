package LeetCode;


import java.util.*;

public class SmallestUniqueSubarray {

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;

        for (int len = 1; len <= n; len++) {

            HashMap<List<Integer>, Integer> map = new HashMap<>();

            for (int i = 0; i <= n - len; i++) {

                List<Integer> sub = new ArrayList<>();

                for (int j = i; j < i + len; j++) {
                    sub.add(nums[j]);
                }

                map.put(sub, map.getOrDefault(sub, 0) + 1);
            }

            for (int count : map.values()) {
                if (count == 1) {
                    return len;
                }
            }
        }

        return -1;
    }

    // Main method to test the solution
    public static void main(String[] args) {

        SmallestUniqueSubarray obj = new SmallestUniqueSubarray();

        int[] nums = {1, 2, 1, 3, 2};

        int result = obj.smallestUniqueSubarray(nums);

        System.out.println("Answer: " + result);
    }
}

