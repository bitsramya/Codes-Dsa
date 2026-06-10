package Day2.Arrays;

import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int[] arr=new int[]{0,1,0,3,12};
        int count=0;
        int[] res=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            if (arr[i]==0) {
                count++;                
            }
            else{
                res[i-count]=arr[i];
            }
        }
        for(int i=arr.length-count;i<arr.length;i++){
            res[i]=0;
        }
        System.out.println(Arrays.toString(res));
    }
}
