import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter Value of n : ");
        int n= sc.nextInt();
        sc.close();

        if(n%2==0){
            System.out.println( n + " is a even Number");
        }
        else{
            System.out.println(n + " is Odd Number");
        }
    }
}
