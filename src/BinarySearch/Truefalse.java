package BinarySearch;

public class Truefalse {
    public static void main(String args[]){
        System.out.println("return true or false");
        int arr[] = {1,2,3,4,6};
        int x = 6;
        boolean result = returnTrue(arr,x);
        System.out.println("Output: " +result);
    }
    public static boolean returnTrue(int arr[],int x){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = (start+end);
            if(arr[mid]==x){
                return true;
            }
            else if(arr[mid]>x){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return false;
    }
}
