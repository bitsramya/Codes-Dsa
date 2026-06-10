package Day7;

import java.util.Scanner;

public class StringContainNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            String s=sc.next();
            boolean flag=false;
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)>='0' && s.charAt(j)<='9'){
                    flag=true;
                    break;
                }
            }
            if(flag){
                System.out.println("String contains number");
            }else{
                System.out.println("String does not contain number");
            }
        }sc.close();
    }
}
