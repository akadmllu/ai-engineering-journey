import java.util.Arrays;

public class MergeSortedArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int k = m + n - 1;

        while (m > 0 && n > 0) {
            if (nums1[m - 1] > nums2[n - 1]) {
                nums1[k--] = nums1[--m];
            } else {
                nums1[k--] = nums2[--n];
            }
        }

        while (n > 0) {
            nums1[k--] = nums2[n - 1];
            n--;
        }
    }
    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5, 8, 0, 0 ,0, 0};
        int[] nums2 = {2, 4, 6, 7};
        int m = 4;
        int n = 4;

        merge(nums1, m, nums2, n);

        System.out.println(Arrays.toString(nums1));
    }
}
