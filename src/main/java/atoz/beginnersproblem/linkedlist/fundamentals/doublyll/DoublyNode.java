package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class DoublyNode {
    int data;
    DoublyNode prev;
    DoublyNode next;

    public DoublyNode(int data, DoublyNode prev, DoublyNode next){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }
}
