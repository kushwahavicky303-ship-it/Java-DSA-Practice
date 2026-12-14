package BinarySearch;

public class MinRotatedArray {

    public static void main(String args[]){
        int[] arr = {40,50,60,65,66,70,10,20,30,};
        int n = arr.length;
        int start = 0;
        int end = n-1;
        int ans = -1;
        while(start<=end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] <= arr[n - 1]) {
                ans = mid;
                end = mid - 1;
            }
            else{
                start = mid+1;
            }
        }
        System.out.println("Min element is: " +ans);

    }
}
