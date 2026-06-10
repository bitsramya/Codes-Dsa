package Day2.Arrays;

// import java.util.Scanner;J

public class LeftRotationArray {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5,6,7,8,9};
        
        int[] res=new int[arr.length];

        for(int i=0;i<arr.length-1;i++){
            res[i]=arr[i+1];
        }
        res[arr.length-1]=arr[1-1];
    for(int i=0;i<arr.length;i++){
        System.out.println(res[i]);
    }
    
    }


}
