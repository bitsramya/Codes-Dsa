import java.util.Scanner;

public class Grading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks of 5 Subjects: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();

        sc.close();
        int sum = s1+s2+s3+s4+s5;
        float avg = sum/5;
        System.out.println("Percentage : "+avg);

        if(avg > 90 && avg <=100)
            System.out.println("Grade A");
        else if(avg > 80 && avg <=90)
            System.out.println("Grade B");
        else if(avg > 60 && avg <=80)
            System.out.println("Grade C");
        else if(avg <60)
            System.out.println("Grade D");
        else
            System.out.println("Error.......!!!");
    }
}
