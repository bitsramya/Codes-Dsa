package Day4;

public class Equals {
    public static void main(String[] args) {
        String s1=new String("Venom");
        String s2=new String("Venom");
        String s3="Venom";
        String s4="Venom";

        System.out.println(s1==s2);
        System.out.println(s3==s4);
        System.out.println(s2==s4);
        
        System.out.println(s1.equals(s2));
        System.out.println(s3.equals(s4));
        System.out.println(s2.equals(s4));
        System.out.println(s3);


        System.out.println();

        StringBuffer sb1=new StringBuffer("Venom");
        StringBuffer sb2=new StringBuffer("Venom");
        
        System.out.println(sb1==sb2);
        System.out.println(sb1.equals(sb2));
    }
}
