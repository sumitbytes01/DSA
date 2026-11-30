package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class ReverseLinkedList {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        TraversalInLinkedList.printLinkedListRecursive(reverseLL(head));
    }

    private static Node reverseLL(Node head) {
        Node current = head;
        Node prev = null;
        Node temp = null;
        while (current != null){
            temp = current.next;
            current.next = prev;
            prev  = current;
            current = temp;
        }
        return prev;
    }
}
