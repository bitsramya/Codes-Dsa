package Day4;

public class Example2 {
    public static void main(String[] args) {
        String s1="UCCME";
        String s2="UC"+"CME";
        System.out.println(s1==s2);

        String s6="Uc";
        String s7=s6 + "me";

        System.out.println(s6==s7);
        final String s8="UC";
        String s9=s8+"CME";

        System.out.println(s2==s9);
    }
}
