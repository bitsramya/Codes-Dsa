import java.util.Scanner;

public class SwapWithoutTemp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Values of A & B : ");
        int a= sc.nextInt();
        int b= sc.nextInt();
        sc.close();
        
        System.out.println("Before Swap value of A: "+a);
        System.out.println("Before Swap value of B: "+b);

        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("After Swap : A : "+a);
        System.out.println("After Swap : B : "+b);

    }
}