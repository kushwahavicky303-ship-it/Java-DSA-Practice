
package BinarySearch;

import java.util.Arrays;

public class firstandlast {

    public static void main(String args[]) {

        int nums[] = {5, 7, 7, 8, 8, 10};
        int target = 8;

        int result[] = searchRange(nums, target);

        System.out.println(Arrays.toString(result));
    }

    public static int[] searchRange(int[] nums, int target) {

        int start = 0;
        int end = nums.length - 1;
        int first = -1;
        int last = -1;

        // First Occurrence
        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                first = mid;
                end = mid - 1;
            }
            else if (nums[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        // Last Occurrence
        start = 0;
        end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                last = mid;
                start = mid + 1;
            }
            else if (nums[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return new int[]{first, last};
    }
}
