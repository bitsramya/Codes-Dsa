package Day9;
public class StackImplement {
    int arr[]=new int[5];
    int top=-1;
    void push(int data){
        if(top==arr.length-1){
            System.out.println("Stack Overflow");
            return;
        }
        ++top;
        arr[top]=data;
        System.out.println("Pushed "+data);
    }
    void pop(){
        if(top==-1){
            System.out.println("Stack UnderFlow");
            return;
        }
        int data=arr[top];
        --top;
        System.out.println("Popped "+data);
    }
    void peek(){
        if(top==-1){
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Peeked "+arr[top]);
    }
    void display(){
        if(top==-1){
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack elements:");
        for(int i=top;i>=0;i--){
            if(i==0){
                
            System.out.print(arr[i]);
            }
            else{
                
            System.out.print(arr[i]+"->");
            }
        }
    }
    void count(){
        if(top==-1){
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Number of elements in stack: "+(top+1));
    }
    void count1(){
        if(top==-1){
            System.out.println("Stack is empty");
            return;
        }
        int c=0;
        for(int i=0;i<=top;i++){
            c++;
        }
        System.out.println(c);
    }
    public static void main(String[] args) {
        StackImplement s=new StackImplement();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        s.peek();
        s.pop();
        s.pop();
        s.peek();
        s.push(35);
        s.push(35);
        s.push(35);
        s.peek();
        s.display();
        
        System.out.println();
        s.count();
        s.count1();
    }
}