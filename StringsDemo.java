package Day4;

public class StringsDemo {
    public static void main(String[] args) {
        String s=new String("Vivek");
        s.concat(" Trainer");

        StringBuffer sb=new StringBuffer("Venom");
        sb.append(" Gamer");
        
        System.out.println(s);
        System.out.println(sb);
    }
}
