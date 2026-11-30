package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class ReverseDoublyLL {
    static void main() {
        DoublyNode head = DoublyLinkedListCustom.createLinkedList(false);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
        System.out.println("=====================================");
        head = reverseDouble(head);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
    }

    private static DoublyNode reverseDouble(DoublyNode head) {
        if(head == null || head.next==null)
            return head;

        DoublyNode current = head;
        DoublyNode newHead = null;
        while (current != null){
            // Swap next and prev
            DoublyNode temp =  current.next;
            current.next = current.prev;
            current.prev = temp;
            newHead = current;
            // Move to the next node in original order
            current = current.prev;
        }
    return newHead;
    }
}
