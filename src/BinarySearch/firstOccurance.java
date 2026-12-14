package BinarySearch;

public class firstOccurance {
    public static void main(String args[]){
        System.out.println("binary search using first accourance");
        int arr[] ={1,1,1,2,2,2,3,3,4,5,5,5,6,7,8,11,11};
        int target = 5;
        int result = firstOccurance(arr,target);
        System.out.println("First occurance index is: " +result);

    }
    public static int firstOccurance(int arr[], int target){
        int start = 0;
        int end = arr.length-1;
        int idx = -1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid] == target){
                idx = mid;
                end = mid-1;
            }
            else if(arr[mid]>target){
                end = mid-1;
            }
            else{
                start = mid+1;
            }

        }
        return idx;
    }
}
