package Day2;

import java.util.*;
// import java.math.*;

public class ArmStrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.close();

        double sum=0,rem;
        int temp=n;
        int t=n;
        int count=0;
        while (t!=0) {
            t=t/10;
            count++;
        }
        while (n!=0) {
            rem=n%10;
            sum=sum+ Math.pow(rem, count);
            n=n/10;
            // 
        }
        // System.out.println(sum);
        if (temp==sum) {
            System.out.println(sum +" Its is armstong");
        }
        else{
            System.out.println("Not an Armstrong");
        }
    }
}
