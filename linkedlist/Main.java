package linkedlist;

public class Main {
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.add(2);
        list.add(3);
        list.add(5);
        list.printValues();
        list.addFirst(6);
        list.printValues();
        list.delete(5);
        list.printValues();
    }
}
