package Day6.CSE;



public class Student3 {
    public String name;
    String subject;
    public int amount;
    protected String department;

    public void setAmount(int amount){
        this.amount=amount;
    }

    public int printAmount(){
        return this.amount;
    }
    
}



//Design a student class to demonstrate access modifiers and data hiding concepts.
/*
the class should be related to a CSE student record and sholud be placed in CSE folder 
while another class for management department can be placed in management folder to test Access behavior


CSE.Student-
Name-Public
subject-For Same Package
Amount-For same package
Department

Management folder;

Use diff Access modifiers for this members and Show
List which members can be accesed inside the class
2.WHich members can be Accessed from another class in same package
3.Which members can be accesed from another package
4.Which members are hidden

2 folders CSE and Management
*/
