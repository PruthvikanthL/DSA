package stack;

public class Stack {
    int[] arr=new int[5];
    int top,size;
    public Stack(){
        top=-1;
        size=arr.length;
    }
    public void push(int data){
        if(top<size){
            top++;
            arr[top]=data;
        }
        else{
            System.out.println("Stack overflow");
        }
    }
    public int pop(){
        if(top>-1) {
            return arr[top--];
        }
        else{
            System.out.println("Stack Underflow");
        }
        return 0;
    }
    public int peek(){
        return arr[top];
    }
    public void printStack(){
        for(int i = 0; i <= top; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
