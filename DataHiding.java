package Day6;

public class DataHiding {
    Test t=new Test();
    
    public static void main(String[] args) {
        
        Test t=new Test();
    
        t.setA(100);

       
        System.out.println(t.d);

    }
}
