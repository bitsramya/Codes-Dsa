package Day6.Management;

public class Student {
    public String name="Venom";
    private String Subject= "java";
    protected Double amount=1000.0;
    String department="CSE";

    public void display(){
        System.out.println("Name: "+name);
        System.out.println("Subject: "+Subject);
        System.out.println("Amount: "+amount);
        System.out.println("Department: "+department);
    }
}
