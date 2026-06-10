package Day6;

class A{
    public void m1(){
        System.out.println("Class A");
    }
}
class B extends A{
    public void m1(){
        System.out.println("Class B");
    }
}

public class TypesOfInheritance{
    public static void main(String[] args) {
        B a=new B();
        a.m1();
        
    }
}