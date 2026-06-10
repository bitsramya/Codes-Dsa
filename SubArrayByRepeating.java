package Day5;

import java.util.Scanner;

public class SubArrayByRepeating {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            System.out.println("Enter Element");
            arr[i]=sc.nextInt();
        }
        //to check values repeationg the most
        int max=0;
        int count=0;
        for(int i=0;i<size;i++){
            int c=0;
            for(int j=0;j<size;j++){
                if(arr[i]==arr[j]){
                    c++;
                }
            }
            if(c>count){
                count=c;
                max=arr[i];
            }
        }
        System.out.println(max);

        // //make the arrays into subarray by repeating the most repeated element
        // int[] sub=new int[count];
        // for(int i=0;i<count;i++){
        //     sub[i]=max;
        // }
        // System.out.println("Subarray:");
        // for(int i=0;i<count;i++){
        //     System.out.print(sub[i]+" ");
        // }

        //Making the subarrays where the subarray have unique values
        // int[] sub=new int[count];
        // int index=0;

        sc.close();
    }
}

