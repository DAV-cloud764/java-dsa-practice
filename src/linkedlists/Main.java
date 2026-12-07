package linkedlists;

public class Main {

    public static void main(String[] args){
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.next = third;
        third.next = null;

        Node head = first;

        Node current = head;

        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}
