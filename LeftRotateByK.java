package Day3;

import java.util.Arrays;

public class LeftRotateByK {
    public static void solution(int[] arr,int k){
        for(int i=0;i<k;i++){
            LeftRotateByOne.solution(arr);
        }
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,0};
        int k=3;
        solution(arr, k);
        System.out.println(Arrays.toString(arr));
    }
}
