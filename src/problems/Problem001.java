package src.problems;

import java.util.HashMap;

/**
 * Problem 001 - Two Sum
 * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
 * You can return the answer in any order.
 * 
 * Example:
 * Input: nums = [2,7,11,15], target = 9
 * Output: [0,1]
 * Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
 * 
 * Constraints:
 * 2 <= nums.length <= 10^4
 * -10^9 <= nums[i] <= 10^9
 * -10^9 <= target <= 10^9
 * Only one valid answer exists.
 */
public class Problem001 {
    public static void run() {
        System.out.println("Problem 001 - Two Sum");
        int[] result;
        try {
            result = twoSum(new int[]{2,7,11,15}, 9);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        System.out.println("Result: " + result[0] + ", " + result[1]);

    }

    // O(n^2) solution
    public static int[] twoSum(int[] nums, int target) {
        int x, y, j;
        for (int i = 0; i < nums.length; i++) {
            x = nums[i];
            y = target - x;
            if( x + y == target ) {
                for (j = i + 1; j < nums.length; j++) {
                    if (nums[j] == y) {
                        return new int[]{i, j};
                    }
                }
            }
        }
        return null;
    }

    // O(n) solution using a hash map
    public static int[] twoSumHashMap(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return null;
    }
}
