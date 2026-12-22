package LinkedList.Basics;

public class Basics01 {
    public static void main(String args[]){
        System.out.println("Linked list implementation");
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);
        Node fifth= new Node(50);
        //connecting nodes
        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;

        //printing nodes
        System.out.print(first.data+ " ");
        System.out.print(first.next.data+ " ");
        System.out.print(first.next.next.data+ " ");
        System.out.print(first.next.next.next.data+ " ");
        System.out.print(first.next.next.next.next.data+ " ");
    }
}
class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
    }
}