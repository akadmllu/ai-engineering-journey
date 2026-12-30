import java.util.Arrays;

public class MoveZeros {

    public static void swap(int[] nums, int slow, int fast) {
    
        int temp = nums[slow];
        nums[slow] = nums[fast];
        nums[fast] = temp;
    }
    
    public static int moveZeroes(int[] nums) {
    
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                swap(nums, slow, fast);
    
                slow++;
            }
        }
        
        return slow;
    }
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        int uniqueIndex = moveZeroes(nums);        
        Arrays.stream(nums, 0, uniqueIndex).forEach(n -> System.out.print(n + " "));
    }
}