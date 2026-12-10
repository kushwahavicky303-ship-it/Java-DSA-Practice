package BinarySearch;

public class recursiveBinarySearch {

    static int binarySearch(int[] arr,int target,int start,int end){
        //base condition
        if(start>end){
            return -1;
        }
        //find middle index
        int mid = (start+end)/2;
        //find target
        if(arr[mid] == target){
            return mid;
        }
        //find right half
        else if(arr[mid]<target){
            return binarySearch(arr,target,mid+1,end);
        }
        else{
            return binarySearch(arr,target,start,mid-1);
        }
    }
    public static void main(String args[]){
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int n = arr.length;
        int target = 70;
        int result = binarySearch(arr,target,0,n-1);
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
