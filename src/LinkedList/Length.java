package LinkedList;

public class Length {
    static int length(Node head){
        Node temp = head;
        int count =0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    public static void main(String args[]){
        System.out.println("finding the length of LinkedList");
        Node l1 = new Node(10);
        Node l2 = new Node(20);
        Node l3 = new Node(30);
        Node l4 = new Node(40);
        Node l5 = new Node(50);

        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next = l5;

        int result = length(l1);
        System.out.println("Length: " +result);
    }
}
class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}