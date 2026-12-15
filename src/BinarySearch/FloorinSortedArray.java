package BinarySearch;

public class FloorinSortedArray {
    public static void main(String args[]){
        System.out.println("floor in sorted array: ");
        int[] arr = {1,2,4,10,10,12,19};
        int x = 12;
        int result = floorElement(arr,x);
        System.out.println(+result);
    }
    public static int floorElement(int[] arr, int x){
        int start = 0;
        int end = arr.length-1;

        int idx = -1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid]>x){
                end = mid-1;
            }
            else if (arr[mid]<x){
                idx = mid;
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return idx;
    }
}
