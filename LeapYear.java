import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Year : ");
        int n= sc.nextInt();
        sc.close();

        if (n%4 == 0 && n%100 !=0) {
            System.out.println(n + " is a Leap Year");
        }
        else if(n%400 == 0){
            System.out.println(n + " is a leap Year");
        }
        else {
            System.out.println("Not a Leap Year");
        }
    }
}
