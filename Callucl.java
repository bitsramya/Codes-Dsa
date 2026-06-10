import java.util.Scanner;

public class Callucl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Values of A & B Operands : ");
        int a= sc.nextInt();
        int b= sc.nextInt();
        System.out.println("Enter the operation");
        char ch= sc.next().charAt(0);
        sc.close();

        switch (ch) {
            case '+':
                System.out.println(a+b);
                break;
            case '-':
                System.out.println(a-b);
                break;
            case '*':
                System.out.println(a*b);
                break;
            case '/':
                if (b==0) {
                    break;
                }
                else{
                    System.out.println(a/b);
                    break;
                }
            case '%':
                System.out.println(a%b);
                break;        

            default:
                System.out.println("Invalid...!!");
                break;
        }
    }
}
