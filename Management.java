package Day6.Management;

import Day6.CSE.Student3;

public class Management {
    public static void main(String[] args) {
        Student3 s=new Student3();
        System.out.println(s.name);
        s.setAmount(10000);
        System.out.println(s.printAmount());
    }
}
