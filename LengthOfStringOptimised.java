package Day4.Strings;

import java.util.Scanner;

public class LengthOfStringOptimised {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
        int count = 0;
        for (char c : s.toCharArray()) {
            count++;
            System.out.println(c);
        }
        System.out.println(count);

    }
}
