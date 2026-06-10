package Day12;

import java.util.Scanner;

public class DynProg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int s=0;
        for(int i=0;i<n;i++){
            s=s+i;
            arr[i]=s;
        }
        int tar=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==tar){
                System.out.println(i+1);
                break;
            }
        }
        sc.close();
    }
}
