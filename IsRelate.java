package Day6;

class P {
    int a=10;
    int b=20;
    public void m1(){
        System.out.println("*");
    }
}
class C extends P{
    int c=30;
    public void m2(){
        System.out.println("^_^");
    }
    

}
public class IsRelate{
    public static void main(String[] args) {
        C c=new C();
        int k=c.a;
        System.out.println(k);
        System.out.println(c.c);
        //case 1
        C c1=new C();
        c1.m1(); //Valid
        c1.m2();//Valid

        //Case 2
        P p1=new P();
        p1.m1();  //Valid
        //p1.m2();  Invalid

        //Case 3
        P p2=new C();  //Parent only not child 
        p2.m1();   //Valid
        //p2.m2();  Invalid


        //case 4
        // C c2=new P();  Invalid due to object refernce C
        //Child cannot refer to parent.
        //CompileTimeError CTE...
        
    }
}

