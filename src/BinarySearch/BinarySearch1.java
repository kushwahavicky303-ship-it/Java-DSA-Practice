package BinarySearch;

public class BinarySearch1 {
    public static void main(String args[]){
        System.out.println("welcome to the binary search:");
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int target = 70;
        int n = arr.length;
        int start = 0;
        int end = n-1;
        while(start <= end){
            int mid = (start+end)/2;//int mid = (start + end) / 2;
            if(arr[mid] == target){
                System.out.println("Element found at index: " +mid);
                return;
            }
            else if(arr[mid]<target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        System.out.println("elemnt not found:");
    }
}
