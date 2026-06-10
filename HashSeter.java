package Day8;
import java.util.*;

public class HashSeter {
    public static void main(String[] args) {
        HashSet<Integer> hs=new HashSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        System.out.println(hs);
        LinkedList<Integer> ll=new LinkedList<>(hs);
        System.out.println(ll);
    }
}
