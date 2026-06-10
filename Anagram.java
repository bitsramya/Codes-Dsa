package Day4.Strings;

import java.util.*;

public class Anagram {
    public static void solution(String s1,String s2){
        if(s1.length()!=s2.length()){
            System.out.println("Not anagram");
        }
        else{
            char[] ch1=new char[s1.length()];
            char[] ch2=new char[s2.length()];

            ch1 = s1.toCharArray();
            ch2 = s2.toCharArray();

            
            //Sort array
            Arrays.sort(ch1);
            Arrays.sort(ch2);

            if(Arrays.equals(ch1, ch2)){
                System.out.println("Anagram");
            }
            else{
                System.out.println("Not anagram");
            }
    }
}
    public static void main(String[] args) {
        String s1="listen";
        String s2="silent";

            solution(s1, s2);


}
}

    