public class Search {
    //for how many time the target occurs
    public static int linear(int arr[], int target, int i){
        
        if(i == arr.length){
            return 0;
        }
        int count =0;
        if(arr[i] == target){
            count++;
        }
        return count+linear(arr, target, i+1);
    }

    //_______________________________________________________________________________________________
    //Binary search
    public static int binary(int arr[], int target, int start, int end){
        if(start > end){
            return -1;
        }
        int mid = (start+end)/2;
        if(arr[mid]== target){
            return mid;
        }else if(arr[mid]<target){
            return binary(arr, target, mid+1, end);
        }
        return binary(arr, target, start, mid-1);
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        //System.out.println(linear(arr, 2, 0));
        System.out.println(binary(arr, 2, 0, arr.length));
    }
}
