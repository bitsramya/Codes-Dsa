package Day6;

public class Case2 {
    // public void m2(String s){
    //     System.out.println("*");
    // }
    public void m2(StringBuffer s){
        System.out.println("^");
    }
    public void m2(Object a){
        System.out.println("@");
    }
    public static void main(String[] args) {
        Case2 c=new Case2();
        c.m2(new Object());
        c.m2("Venom");
        // c.m2(null);
    }
}
