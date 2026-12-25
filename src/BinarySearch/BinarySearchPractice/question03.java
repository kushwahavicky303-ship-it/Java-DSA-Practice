package BinarySearch.BinarySearchPractice;

public class question03 {
    public static void main(String args[]){
        System.out.println("find first and last position of array:");
        int arr[] = {10,20,20,40,40,50,50,80,90};
        int target=50;
        int result1 = searchRange(arr,target);
        System.out.println("first position is at idx: "+result1);
        int result2 = searchLastPosition(arr,target);
        System.out.println("last position is at idx: "+result2);

    }
    public static int searchRange(int arr[], int target){
        int start = 0;
        int end = arr.length-1;
        int idx =-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]==target){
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
    //Last occurance
    public static int searchLastPosition(int[] arr, int target){
        int start =0;
        int end = arr.length-1;
        int idx =-1;
        while(start<=end){
            int mid =start+(end-start)/2;
            if(arr[mid]==target){
                idx = mid;
                start = mid+1;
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
