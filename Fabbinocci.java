package Day5;

import java.util.Scanner;

public class Fabbinocci {
    public static int fab(int n){
        if(n==1){
            return 1;
        }
        if(n==0){
            return 0;
        }
        return fab(n-1)+fab(n-2);
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.close();

        System.out.println(fab(n));

        
    }
}
