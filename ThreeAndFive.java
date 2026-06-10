import java.util.Scanner;

public class ThreeAndFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Value of n : ");
        int n= sc.nextInt();
        sc.close();
        if(n%5 == 0 && n%3 == 0){
            System.out.println("Zoom");
        }
        
        else if(n%3 == 0){
            System.out.println("Zip");
        }
        else if(n%5 == 0){
            System.out.println("Zap");
        }
        else{
            System.out.println("Not Divisible by any");
        }

    }
}
