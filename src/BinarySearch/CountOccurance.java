package BinarySearch;

public class CountOccurance {

    public static void main(String args[]) {

        int[] arr = {1, 2, 2, 2, 3, 4, 4, 5, 5, 5, 5, 6};
        int target = 5;

        int result = countElement(arr, target);

        System.out.println(result);
    }

    public static int countElement(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        int first = -1;
        int last = -1;

        // First occurrence
        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                first = mid;
                end = mid - 1;
            }
            else if (arr[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        // Target not found
        if (first == -1) {
            return 0;
        }

        // Reset pointers
        start = 0;
        end = arr.length - 1;

        // Last occurrence
        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                last = mid;
                start = mid + 1;
            }
            else if (arr[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return last - first + 1;
    }
}