package BinarySearch.BinarySearchPractice;

public class question02 {
    public static void main(String args[]){
        int arr[] = {10,20,30,40,50};
        int target =40;
        int result = searchInsert(arr,target);
        System.out.println(result);


    }
    public static int searchInsert(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]>target){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return start;
    }
}
