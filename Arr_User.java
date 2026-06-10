package Day2.Arrays;

import java.util.Scanner;

public class Arr_User {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of Array : ");
        int size=sc.nextInt();
        int sum=0;

        int[] arr=new int[size];

        for(int i=0;i<size;i++){
            System.out.println("Enter Value of array :");
            arr[i]=sc.nextInt();
        }
        sc.close();

        for(int j=0;j<size;j++){
            sum = sum + arr[j];
        }

        System.out.println(sum);
    }
}
