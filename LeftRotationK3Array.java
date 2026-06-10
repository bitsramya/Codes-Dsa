package Day2.Arrays;

import java.util.Scanner;

// import java.util.Scanner;J

public class LeftRotationK3Array {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5,6,7,8,9};
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        sc.close();
        
        int[] res=new int[arr.length];

        for(int i=0;i<arr.length-k;i++){
            res[i]=arr[i+k];
        }
        for(int i=arr.length-k;i<arr.length;i++){
            res[i]=arr[i-(arr.length-k)];
        }
    for(int i=0;i<arr.length;i++){
        System.out.println(res[i]);
    }
    
    }


}
