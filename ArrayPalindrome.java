package Day2.Arrays;

public class ArrayPalindrome {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,3,2,1};

        int[] rev=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            rev[i]=arr[arr.length-1-i];
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=rev[i]){
                System.out.println("Not a palindrome");
                return;
            }
            
        }
        System.out.println("Palindrome");
    }
}
