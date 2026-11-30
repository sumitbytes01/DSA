package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class DoublyLinkedListCustom {
    public static DoublyNode createLinkedList(boolean isReverse){
        DoublyNode n1 = new DoublyNode(1, null, null);
        DoublyNode n2 = new DoublyNode(2, null, null);
        n1.next = n2;
        n2.prev = n1;
        DoublyNode n3 = new DoublyNode(3, null, null);
        n2.next = n3;
        n3.prev = n2;
        DoublyNode n4 = new DoublyNode(4, null, null);
        n3.next = n4;
        n4.prev = n3;
        DoublyNode n5 = new DoublyNode(5, null, null);
        n4.next = n5;
        n5.prev = n4;
        DoublyNode n6 = new DoublyNode(6, null, null);
        n5.next = n6;
        n6.prev = n5;
        if(isReverse)
            return n6;
        return n1;

    }
}
