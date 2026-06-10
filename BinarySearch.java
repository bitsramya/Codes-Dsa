package Day10;

import java.util.*;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int target=sc.nextInt();
        sc.close();
        int low=0,high=size-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                System.out.print("Element Found at index "+(mid+1));
                return;
            }
            else if(arr[mid]>target){
                low++;
            }
            else{
                high--;
            }
        }

    }
}
