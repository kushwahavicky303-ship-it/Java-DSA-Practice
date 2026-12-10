package mergeSort;

public class mergesortAscending {
    public static void main(String args[]){
        System.out.println("ascending order using merge sort:");
        int[] arr ={38,27,43,10};
        mergeSort(arr,0,arr.length-1);
        for(int num:arr){
            System.out.print(num+ " ");
        }
    }
    //creating a function mergesort
    static void mergeSort(int[] arr, int left,int right){
        if(left>=right){
            return;
        }
        int mid = left+(right-left)/2;
        mergeSort(arr,left,mid);
        mergeSort(arr,mid+1,right);
        merge(arr,left,mid,right);
    }
    //function to merge two sorted halves
    static void merge(int[] arr, int left, int mid, int right){
        int n1 = mid-left+1;
        int n2 = right-mid;
        int[] a = new int[n1];
        int[] b = new int[n2];
        //copy elements into temporary array
        for(int i=0; i<n1; i++){
            a[i] =arr[left+i];
        }
        for(int j=0; j<n2; j++){
            b[j] =arr[mid+1+j];
        }
        int i=0;
        int j=0;
        int k=left;
        //compare and merge
        while(i<n1 && j<n2){
            if(a[i]<=b[j]){
                arr[k] =a[i];
                i++;
            }
            else{
                arr[k] = b[j];
                j++;
            }
            k++;
        }
        //copy remaining elements
        while(i<n1){
            arr[k] =a[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k] =b[j];
            j++;
            k++;
        }
    }

}
