package Day5;

public class Methods {
    public static void main(String[] args) {
        StringBuffer sb=new StringBuffer();
        sb.append("Vivek ").append("trainer").reverse().insert(2,"xys").delete(3,7);
        System.out.println(sb);
    }
}
