import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Two Sum variants for an unsorted integer array.
 *
 * Main problem: Given an unsorted integer array nums and an integer target,
 * find two distinct elements whose values add up to target.
 *
 * The index-returning methods return 0-based indices and assume
 * exactly one valid pair exists.
 *
 * Example:
 * nums = [2, 7, 11, 15], target = 9
 * indices = [0, 1]
 */
public class TwoSum {

    /**
     * Checks every pair and returns their 0-based indices.
     *
     * Assumes exactly one valid pair exists.
     * Time: O(n^2)
     * Space: O(1)
     */
    public static int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }

        return new int[] { -1, -1 };
    }

    /**
     * Stores previously seen values and their 0-based indices.
     *
     * Assumes exactly one valid pair exists.
     * Time: O(n) average
     * Space: O(n)
     */
    public static int[] twoSumHashMap(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (indexByValue.containsKey(complement)) {
                return new int[] { indexByValue.get(complement), i };
            }

            indexByValue.put(nums[i], i);
        }

        return new int[] { -1, -1 };
    }

    /**
     * Returns whether any two distinct elements add up to target.
     *
     * Returns false if no pair exists.
     * Time: O(n) average
     * Space: O(n)
     */
    public static boolean twoSumHashSet(int[] nums, int target) {
        Set<Integer> seenValues = new HashSet<>();

        for (int num : nums) {
            int complement = target - num;

            if (seenValues.contains(complement)) {
                return true;
            }

            seenValues.add(num);
        }

        return false;
    }

    /**
     * Returns the two values that add up to target.
     *
     * Returns Optional.empty() if no pair exists.
     * Time: O(n) average
     * Space: O(n)
     */
    public static Optional<int[]> twoSumValues(int[] nums, int target) {
        Set<Integer> seenValues = new HashSet<>();

        for (int num : nums) {
            int complement = target - num;

            if (seenValues.contains(complement)) {
                return Optional.of(new int[] { complement, num });
            }

            seenValues.add(num);
        }

        return Optional.empty();
    }

    /**
     * Returns each distinct value pair that sums to target once.
     * Values within each pair are stored in ascending order.
     * Returns an empty set if no pair exists.
     *
     * Time: O(n) average
     * Space: O(n)
     */
    public static Set<List<Integer>> twoSumAllPairs(int[] nums, int target) {
        Set<List<Integer>> pairs = new HashSet<>();
        Set<Integer> seenValues = new HashSet<>();

        for (int num : nums) {
            int complement = target - num;

            if (seenValues.contains(complement)) {
                int first = Math.min(complement, num);
                int second = Math.max(complement, num);

                pairs.add(Arrays.asList(first, second));
            }
            seenValues.add(num);
        }
        return pairs;
    }

    /**
     * Returns all matching index pairs.
     *
     * Returns an empty list if no pair exists.
     * Time: O(n + k) average
     * Space: O(n + k)
     */
    public static List<List<Integer>> twoSumAllPairsIndex(int[] nums, int target) {
        List<List<Integer>> allPairs = new ArrayList<>();
        Map<Integer, List<Integer>> indexByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (indexByValue.containsKey(complement)) {
                List<Integer> indices = indexByValue.get(complement);
                for (int index : indices) {
                    allPairs.add(Arrays.asList(index, i));
                }
            }
            indexByValue.computeIfAbsent(nums[i], value -> new ArrayList<>()).add(i);
        }
        return allPairs;
    }

    /**
     * Returns the total number of index pairs whose values sum to target.
     *
     * Returns 0 if no pair exists.
     * Time: O(n) average
     * Space: O(n)
     */
    public static int twoSumIndexPairCount(int[] nums, int target) {
        int count = 0;
        Map<Integer, Integer> valueCounts = new HashMap<>();

        for (int num : nums) {
            int complement = target - num;

            if (valueCounts.containsKey(complement)) {
                count += valueCounts.get(complement);
            }
            valueCounts.merge(num, 1, Integer::sum);
        }
        return count;
    }

        /**
     * Returns the total number of distinct value pairs that sum to target.
     *
     * Returns 0 if no pair exists.
     * Time: O(n) average
     * Space: O(n)
     */
    public static int twoSumDistinctValueCount(int[] nums, int target) {
        return twoSumAllPairs(nums, target).size();
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 1, 5};//{ 2, 7, 11, 15, 1, 1, 1, 3, 3, 5 };
        int target = 6;

        System.out.println("Pair exists: " + twoSumHashSet(nums, target));

        int[] indices = twoSumHashMap(nums, target);
        System.out.println("Indices: [" + indices[0] + ", " + indices[1] + "]");

        Optional<int[]> values = twoSumValues(nums, target);
        if (values.isPresent()) {
            System.out.println("Values: [" + values.get()[0] + ", " + values.get()[1] + "]");
        } else {
            System.out.println("No pair found.");
        }

        Set<List<Integer>> allPairs = twoSumAllPairs(nums, target);
        System.out.println("All pairs: " + allPairs);

        List<List<Integer>> allPairIndices = twoSumAllPairsIndex(nums, target);
        System.out.println("All pair indices: " + allPairIndices);

        int pairCount = twoSumIndexPairCount(nums, target);
        System.out.println("Total pair count: " + pairCount);

        int distinctValueCount = twoSumDistinctValueCount(nums, target);
        System.out.println("Distinct value pair count: " + distinctValueCount);
    }
}