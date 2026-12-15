package BinarySearch;

public class decreasingOrder {
    public static void main(String args[]){
        System.out.println("decreasing order ");
        int arr[] = {99,88,82,77,75,66,55,44,33,21,12,9,8,5,3,1};
        int target = 55;
        int result = decreasOrder(arr,target);
        System.out.println("Element found at index: " +result);
    }
    public static int decreasOrder(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] > target) {
                start = mid + 1;
            } else if (arr[mid]< target) {
                end = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;

    }
}
