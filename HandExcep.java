package Day7;

import java.util.Scanner;

public class HandExcep {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
        int a=sc.nextInt();
        int b=sc.nextInt();
        try{
            System.out.println(a/b);
        }catch(Exception e){
            System.out.println("Error");
        }
        }
        sc.close();
    }
}
