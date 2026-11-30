package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class InsertAtTheBegining {
    static void main() {
        DoublyNode head = DoublyLinkedListCustom.createLinkedList(false);
        head = insertAtTheBeginning(7, head);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
    }

    private static DoublyNode insertAtTheBeginning(int val, DoublyNode head) {
        DoublyNode newNode = new DoublyNode(val, null, null);
        if(head == null)
            return newNode;
        else{
            newNode.next = head;
            head.prev = newNode;
        }
    return newNode;
    }
}
