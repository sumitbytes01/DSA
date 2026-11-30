package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class InsertAtTheEnd {
    static void main() {
        DoublyNode head = DoublyLinkedListCustom.createLinkedList(false);
        head = insertAtTheEnd(7, head);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
    }

    private static DoublyNode insertAtTheEnd(int val, DoublyNode head) {
        DoublyNode newNode = new DoublyNode(val, null, null);
        if(head == null)
            return newNode;
        DoublyNode curr = head;
        while (curr != null){
            if(curr.next == null){
                curr.next = newNode;
                newNode.prev = curr;
                return head;
            }
            curr = curr.next;
        }
    return head;
    }
}
