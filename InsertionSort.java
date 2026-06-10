package Day10;

import java.util.*;

public class InsertionSort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=1;i<size;i++){
            int j=i-1;
            int curr=arr[i];
            while(j>=0 && arr[j]>curr){//CHecking wr we need to insert element
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=curr;//placing element
            System.out.println(Arrays.toString(arr));
        }
        
        sc.close();
    }
}
