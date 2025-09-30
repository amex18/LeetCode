package test.problems;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Problem001UnitTests {

    @Test
    void testTwoSumBasic() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = src.problems.Problem001.twoSum(nums, target);
        assertNotNull(result);
        assertEquals(0, result[0]);
        assertEquals(1, result[1]);
        System.out.println("testTwoSumBasic passed: " + result[0] + ", " + result[1]);
    }

    @Test
    void testTwoSumDifferentOrder() {
        int[] nums = {3, 2, 4};
        int target = 6;
        int[] result = src.problems.Problem001.twoSum(nums, target);
        assertNotNull(result);
        // Possible answers: [1,2] or [2,1] depending on implementation
        assertTrue((result[0] == 1 && result[1] == 2) || (result[0] == 2 && result[1] == 1));
        System.out.println("testTwoSumDifferentOrder passed: " + result[0] + ", " + result[1]);
    }

    @Test
    void testTwoSumNegativeNumbers() {
        int[] nums = {-1, -2, -3, -4, -5};
        int target = -8;
        int[] result = src.problems.Problem001.twoSum(nums, target);
        assertNotNull(result);
        assertEquals(2, result[0]);
        assertEquals(4, result[1]);
        System.out.println("testTwoSumNegativeNumbers passed: " + result[0] + ", " + result[1]);
    }

    @Test
    void testTwoSumNoSolution() {
        int[] nums = {1, 2, 3};
        int target = 7;
        int[] result = src.problems.Problem001.twoSum(nums, target);
        assertNull(result);
        System.out.println("testTwoSumNoSolution passed: No solution found as expected.");
    }
}