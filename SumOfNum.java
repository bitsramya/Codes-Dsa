package Day2;

import java.util.Scanner;

public class SumOfNum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        sc.close();

        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println("Sum is "+sum);
    }
}
