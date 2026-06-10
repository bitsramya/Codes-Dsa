package Day6;

public class MOverloading {
    public void m1(int a){
        System.out.println(a);
    }
    public void m1(float f){
        System.out.println(f);
    }
    public static void main(String args[]){
        MOverloading t=new MOverloading();
        t.m1(10);
        t.m1(10.2f);
        // t.m1(10.4);
        t.m1('a');
        t.m1(10l);

    }
}
