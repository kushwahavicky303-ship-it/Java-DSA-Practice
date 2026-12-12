package BinarySearch;

public class RotatedArray1 {
    public static void main(String args[]){
        System.out.println("Binary search in rotated sorted array:");
        int[] arr = {40,50,60,70,10,20,30};
        int target = 70;
        int n = arr.length;
        int start =0;
        int end = n-1;
        while(start<=end){
            int mid = start+ (end - start)/2;
            //found element
            if(arr[mid] == target){
                System.out.println("element found: " +mid);
                break;
            }
            //left sorted array
            if(arr[start]<=arr[mid]){
                if(target>=arr[start] && target<arr[mid]){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            //right half sorted array
            else{
                if(target>arr[mid] && target<=arr[end]){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
        }
        System.out.println("not found");
    }

}
