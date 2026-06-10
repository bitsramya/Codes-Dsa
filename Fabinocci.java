import java.util.Scanner;

public class Fabinocci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Value of n : ");
        int n= sc.nextInt();
        sc.close();
        int a=-1, b=1, c;
        System.out.print("Fabinocci Series : "+a+" "+b);
        for(int i=0; i<n; i++){
            c=a+b;
            System.out.print(" "+c);
            a=b;
            b=c;
        }
    }
}
