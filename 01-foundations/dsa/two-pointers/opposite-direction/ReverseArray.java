import java.util.Arrays;

public class ReverseArray {

    public static void swap(int[] nums, int left, int right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }

    public static void reverseArray(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            swap(nums, left, right);

            left++;
            right--;
        }
    }
    
    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6};
        reverseArray(nums);
        System.out.println("Reversed Array" + ": " + Arrays.toString(nums));
    }
}
