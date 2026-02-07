package linkedlist;
class LinkedNode{
    int data;
    LinkedNode next;
    public LinkedNode(int data){
        this.data=data;
        this.next=null;
    }
}

public class DetectCycleInLinkedList {
    public static void main(String[] args) {
        LinkedNode head=new LinkedNode(1);
        head.next=new LinkedNode(2);
        head.next.next=new LinkedNode(3);
        head.next.next.next=new LinkedNode(4);
        head.next.next.next.next=head.next;
        System.out.println(hasCycle(head));
    }
    public static boolean hasCycle(LinkedNode head){
        if(head==null) return false;
        LinkedNode fast=head;
        LinkedNode slow=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

}
