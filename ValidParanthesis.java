package Day9;
import java.util.*;

public class ValidParanthesis {

        public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='{'||ch=='['||ch=='('){
                st.push(ch);
            }else {
                if(st.isEmpty()) return false;
                char t=st.pop();
                if(ch == '}' && t != '{') return false;
                if(ch == ']' && t != '[') return false;
                if(ch == ')' && t != '(') return false;
        }
        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        ValidParanthesis vp=new ValidParanthesis();
        if(vp.isValid(s)){
            System.out.println("Valid");
        }
        else{
            System.out.println("Invalid");
        }
        sc.close();
    }
}
