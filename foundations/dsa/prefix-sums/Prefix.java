import java.util.HashMap;
import java.util.Map;

public class Prefix {

    public static int[] prefixSum(int[] nums) {
        int[] prefixSums = new int[nums.length + 1];

        for(int i = 0; i < nums.length; i++) {
            prefixSums[i + 1] = prefixSums[i] + nums[i];
        }
        return prefixSums;
    }

    public static int rangeSum(int[] prefixSums, int left, int right) {
        return prefixSums[right + 1] - prefixSums[left];
    }

    public static int countSubArraysWithSum(int[] nums, int target) {
        int count = 0;
        Map<Integer, Integer> sumCountMap = new HashMap<>();        
        sumCountMap.put(0, 1); // Initialize with sum 0 having one

        int[] prefixSums = prefixSum(nums);
        for (int i = 1; i < prefixSums.length; i++) {
            int requiredSum = prefixSums[i] - target;
            count += sumCountMap.getOrDefault(requiredSum, 0);
            sumCountMap.put(prefixSums[i], sumCountMap.getOrDefault(prefixSums[i], 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 4, 1, 0, 7 };
        int[] result = prefixSum(nums);
        // Print the result
        for (int sum : result) {
            System.out.print(sum + " ");
        }

        int rangeSumResult = rangeSum(result, 1, 3);
        System.out.println("\nRange Sum from index 1 to 3: " + rangeSumResult);

        System.out.println("Count of subarrays with sum 7: " + countSubArraysWithSum(nums, 7));

    }
}
