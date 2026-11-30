package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class LinkedListCustom {
    public static Node createLinkedList(){
        Node n1 = new Node(1, null);
        Node n2 = new Node(2, null);
        n1.next = n2;
        Node n3 = new Node(3, null);
        n2.next = n3;
        Node n4 = new Node(4, null);
        n3.next = n4;
        Node n5 = new Node(5, null);
        n4.next = n5;
        Node n6 = new Node(6, null);
        n5.next = n6;
        return n1;

    }

    public static Node createLinkedList1(){
        Node n1 = new Node(4, null);
        Node n2 = new Node(5, null);
        n1.next = n2;
        Node n3 = new Node(6, null);
        n2.next = n3;
        return n1;

    }

    public static Node createLinkedList2(){
        Node n1 = new Node(1, null);
        Node n2 = new Node(2, null);
        n1.next = n2;
        Node n3 = new Node(3, null);
        n2.next = n3;
        return n1;
    }
}
