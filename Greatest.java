import java.util.Scanner;

public class Greatest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 3 values A & B & C :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a>b && a>c)
            System.out.println(a + " is greatest number");
    
        if (b>a && b>c) {
            System.out.println(b + " is Greatest Number");
        }
        if (c>a && c>b) {
            System.out.println(c + " is Greatest Number");
        }
        sc.close();
    }
}
