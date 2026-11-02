/**
 * Problem: Given an integer array numbers sorted in ascending order
 * and an integer target, return the 1-based positions of two distinct
 * elements whose values add up to target.
 *
 * Assume exactly one valid pair exists.
 *
 * Example:
 * numbers = [2, 7, 11, 15], target = 9
 * answer = [1, 2]
 */
public class TwoSumSorted {

    /**
     * Uses pointers at the start and end of the already sorted array.
     * The input is not sorted or modified by this method.
     *
     * Time: O(n)
     * Space: O(1)
     */
    public static int[] twoSumSortedTwoPointers(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                // Convert zero-based array positions to 1-based positions.
                return new int[] { left + 1, right + 1 };
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] { -1, -1 };
    }

    public static void main(String[] args) {
        int[] numbers = { 2, 7, 11, 15 };
        int target = 17;

        int[] result = twoSumSortedTwoPointers(numbers, target);
        System.out.println("Positions: [" + result[0] + ", " + result[1] + "]");
    }
}