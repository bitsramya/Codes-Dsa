package Day7;

public class ThrowsExcp {
    public static void main(String[] args) {
        int n=300;
        try{
            if(n>35){
                throw new ArithmeticException(" > 35");
             }else{
                System.out.println("It is less than 35");
             }
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
            }
        }
    }

