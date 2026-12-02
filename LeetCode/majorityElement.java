package LeetCode;


public class majorityElement {

    public static int majorityelement(int[] nums) {

        int candidate = 0;
        int count = 0;

        for (int num : nums) {

            if (count == 0) { // count == 0 -> Choose a new candidate
                candidate = num;
            }

            if (num == candidate) {  // num == candidate -> count++ incease votes
                count++;
            } else {
                count--;  // count-- -> decrease votes
            }
        }

        return candidate;
    }

    public static void main(String[] args) {

        int[] nums = {2, 2, 1, 1, 1, 2, 2};

        int result = majorityelement(nums);

        System.out.println("Majority Element: " + result);
    }
}

