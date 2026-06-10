import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        // System.out.println("Hello World");
        // System.out.print("How are you?");
        // System.out.printf("\n%2f",2.1234);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        System.out.println("You entered: " + a);
        sc.close();
    }
}
