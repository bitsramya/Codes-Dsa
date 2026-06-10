package Day11;

import java.util.Scanner;

// import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class LinkedLists {
    Node head;
    public void adf(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            return;
        }
        nn.next=head;
        head=nn;
    }
    public void adl(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=nn;
    }
   public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }
    public void count(){
        int count=0;
        Node temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        System.out.println("Nodes : "+count);
    }
    public void delf(){
        if(head==null){
            System.out.println("Null");
            return;
        }
        head=head.next;
    }
    public void dell(){
        if(head==null){
            System.out.println("Null");
            return;
        }
        Node temp=head;
        while (temp.next.next!=null) {
            temp=temp.next;
        }
        temp.next=null;
    }
    public static void main(String[] args) {
        LinkedLists ob=new LinkedLists();
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       ob.adl(n);
       sc.close();
    }
}
