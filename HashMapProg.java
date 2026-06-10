package Day8;

import java.util.*;

public class HashMapProg {
    public static void main(String[] args) {
        HashMap<String, Integer> map=new HashMap<>();
        // Scanner sc=new Scanner(System.in);
        map.put("Venom", 504);
        map.put("Nanna", 508);
        map.put("Chitti", 508);
        System.out.println(map);
    //   for(String c: map.){
    //     System.out.println(c+":"+map.get(c));
    //     if(map.get(c)==99){
    //         System.out.println(c);
    //     }
    //   }
    if(map.containsValue(508)){
        System.out.println(map.values());
    }
}
}
