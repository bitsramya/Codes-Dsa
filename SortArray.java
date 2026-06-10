package Day2.Arrays;

import java.util.Scanner;

public class SortArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of Array : ");
        int size=sc.nextInt();

        int[] arr=new int[size];

        for(int i=0;i<size;i++){
            System.out.println("Enter Value of array :");
            arr[i]=sc.nextInt();
        }
        sc.close();


        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if (arr[j]>arr[j+1]) {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}