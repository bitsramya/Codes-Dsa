package Day7;

import java.util.Scanner;

public class GreaterThanEighteen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
        int n=sc.nextInt();
        sc.close();
        if(n>18){
            throw new ArithmeticException("Eligible to work");
        }
        
        System.out.println("Not eligible to work");
    }catch(ArithmeticException e){
        System.out.println(e.getMessage());
    }

}
}
