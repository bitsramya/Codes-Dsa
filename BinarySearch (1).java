package Day3;

import java.util.Arrays;

public class BinarySearch {
    public static boolean solution(int[] arr,int key){
        //sort array 
        Arrays.sort(arr);

        //Finding mid and comparing with search key

        int start=0;
        int end = arr.length-1;
        while (start<end) {
            int mid = start + (end - start)/2;

            if (key<arr[mid]) {
                end = mid;
            }else if (key>arr[mid]) {
                start = mid+1;
            }
            else {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr={ 2,5,1,3,4,7,6,9,8,10};

        if (solution(arr, 1)) {
            System.out.println("Element Found");
        }
        else{
            System.out.println("Element Not Found");
        }
        
    }
}
