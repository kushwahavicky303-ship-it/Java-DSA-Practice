package BinarySearch;

public class BinarySearch2 {

    static int firstOccurance(int[] arr, int target){
        int start =0;
        int end = arr.length-1;
        int ans = -1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid]==target){
                ans = mid;
                end = mid-1;
            }
            else if (arr[mid] < target) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String args[]){
        int[] arr ={2, 5, 5, 5, 6, 6, 6, 8, 9, 9, 9};
        int target = 5;
        int n=arr.length;
        int result = firstOccurance(arr,target);
        System.out.println("first occurance index is: " +result);

    }
}
