import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoSumSorted {
    
    //Assume Array is already sorted
    public static List<List<Integer>> twoSumAllUniquePairs(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();

        int left = 0;
        int right = nums.length - 1;

        while(left < right) {
            int sum = nums[left] + nums[right];

            if(sum == target) {
                result.add(Arrays.asList(nums[left], nums[right]));
                left++;
                right--;
    
                // Skip duplicates
                while(left < right && nums[left] == nums[left - 1]) {
                    left++;
                }

                while(left < right && nums[right] == nums[right + 1]) {
                    right--;
                }
            }
            else if(sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
        return result;
    }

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
        int[] nums = {1, 1, 2, 2, 3, 3, 4, 4};
        int target = 5;
        List<List<Integer>> pairs = twoSumAllUniquePairs(nums, target);

        System.out.println("Unique pairs that sum to " + target + ": " + pairs);

        int[] result = twoSumSortedTwoPointers(numbers, target);
        System.out.println("Positions: [" + result[0] + ", " + result[1] + "]");
    }
}
