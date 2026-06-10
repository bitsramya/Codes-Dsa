// package Day5;

// import java.util.Scanner;

// public class MethodOverloading {
//     public static int multiply(int a,int b){
//         return a*b;
//     }
//     public static int multiply(int a,int b,int c){
//         return a*b*c;
//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         MethodOverloading m=new MethodOverloading();
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int res=m.multiply(a, b);
//         System.out.println(res);

//         int d=sc.nextInt();
//         int e=sc.nextInt();
//         int f=sc.nextInt();
//         int sol=m.multiply(d,e,f);
//         System.out.println(sol);

//         sc.close();

//     }

// }


package Day5;

import java.util.Scanner;

public class MethodOverloading {

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // System.out.println("Enter either 2 or 3 numbers:");

        String input = sc.nextLine();

        String[] nums = input.split(" ");

        if (nums.length == 2) {

            int a = Integer.parseInt(nums[0]);
            int b = Integer.parseInt(nums[1]);

            System.out.println(multiply(a, b));

        } else if (nums.length == 3) {

            int a = Integer.parseInt(nums[0]);
            int b = Integer.parseInt(nums[1]);
            int c = Integer.parseInt(nums[2]);

            System.out.println(multiply(a, b, c));

        } else {
            System.out.println("Please enter only 2 or 3 numbers.");
        }

        sc.close();
    }
}