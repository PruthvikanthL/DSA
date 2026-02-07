package stack;

public class Main {
    public static void main(String[] args) {
        Stack stack=new Stack();
        stack.push(4);
        stack.push(5);
        stack.push(7);
        stack.push(9);
        stack.push(8);
        stack.printStack();
        System.out.println(stack.peek());
        stack.printStack();
         
    }
}
