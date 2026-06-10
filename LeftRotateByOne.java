package Day3;

import java.util.Arrays;

public class LeftRotateByOne {
    public static void solution(int[] arr){
        int temp=arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,0};
        solution(arr);
        
        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
