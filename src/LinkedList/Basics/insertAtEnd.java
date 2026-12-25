
package LinkedList.Basics;

public class insertAtEnd {

    public static void main(String args[]) {

        System.out.println("Insert node at the end");

        LinkedList ll = new LinkedList();

        ll.insertAtEnd(10);
        ll.insertAtEnd(12);
        ll.insertAtEnd(13);
        ll.insertAtEnd(14);
        ll.insertAtEnd(15);

        ll.display();
    }
}

class EndNode {
    int data;
    EndNode next;

    EndNode(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    EndNode head;

    void insertAtEnd(int data) {

        EndNode newNode = new EndNode(data);

        if (head == null) {
            head = newNode;
            return;
        }

        // Traversal
        EndNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        // Connect new node
        temp.next = newNode;
    }

    // Display method
    void display() {
        EndNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}
