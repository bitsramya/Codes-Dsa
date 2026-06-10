package Day3;

import java.util.Arrays;

public class MovingZerosOptimised {
    public static void solution(int[] arr){
        int k=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]!=0) {
                int temp=arr[i];
                arr[i]=arr[k];
                arr[k]=temp;
                k++;
            }
        }

        
    }
    public static void main(String[] args) {
        int[] arr=new int[]{1,0,-1,2,0,0,3,4};
        
        solution(arr);
        System.out.print(Arrays.toString(arr));
    }
    
}
