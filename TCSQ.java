import java.util.Scanner;

public class TCSQ {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.close();
        int res=1;
        while (n!=0) {
            int digit=n%10;
            res=res*digit;
            n=n/10;
        }
        System.out.println(res);
    }
}
