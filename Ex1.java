package Day5;

public class Ex1 {
    public static void print(int n){
        if(n==0){
            return;
        }
        else{
            
            print(n-1);
            System.out.println(n);
        }
    }
    public static void main(String[] args) {
        print(5);
    }
}
