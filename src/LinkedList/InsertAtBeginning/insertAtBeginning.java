package LinkedList.InsertAtBeginning;

public class insertAtBeginning {
    public static void main(String args[]){
        System.out.println("insert an element at the beginning:");
        LinkedList ll = new LinkedList();
        ll.insertAtbeginning(10);
        ll.insertAtbeginning(20);
        ll.insertAtbeginning(30);
        ll.insertAtbeginning(40);
        ll.insertAtbeginning(50);
        ll.display();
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
class LinkedList{
    Node head;
    void insertAtbeginning(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
}