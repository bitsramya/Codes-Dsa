package Day8;
import java.util.*;

public class LinkedMethodCheck {
   public static void main(String[] args) {
     LinkedList<Integer> ll=new LinkedList<>();
    ll.add(10);
    System.out.println(ll);
    ll.addFirst(90);
    System.out.println(ll);
    ll.addLast(100);
    System.out.println(ll);
    ll.offer(55);
    System.out.println(ll);
    ll.offerFirst(9);
    System.out.println(ll);
    ll.offerLast(3);
    System.out.println(ll);
    System.out.println(ll.get(2));
    System.out.println(ll.getFirst());
    System.out.println(ll.getLast());
    System.out.println(ll.peek());
    System.out.println(ll.peekFirst());
    System.out.println(ll.peekLast());
    System.out.println(ll.remove());
    System.out.println(ll.removeFirst());
    System.out.println(ll.removeLast());
    System.out.println(ll.poll());
    System.out.println(ll.contains(2));
    System.out.println(ll.size());
    System.out.println(ll);


   }
}
