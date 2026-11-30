package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class DoubleLLDeletion {
    static void main() {
        DoublyNode head = DoublyLinkedListCustom.createLinkedList(false);

        head = deleteFromBeginning(head);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
        System.out.println("---------------");
        head = DoublyLinkedListCustom.createLinkedList(false);
        head = deleteAtEnd(head);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
        System.out.println("---------------");
        head = deleteAtPosition(head, 3);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
    }

    private static DoublyNode deleteAtPosition(DoublyNode head, int pos) {
        if(head == null || pos<=0)
            return head;
        if (pos == 1) {
            return deleteFromBeginning(head);
        }
        DoublyNode curr = head;
        for(int i = 1; i<pos-1 && curr!=null; i++){
            curr = curr.next;
        }
        if (curr == null || curr.next == null)
            return head;
        curr.next = curr.next.next;
        if(curr.next!= null)
            curr.next.prev = curr;
    return head;
    }

    private static DoublyNode deleteAtEnd(DoublyNode head) {
        if(head == null || head.next == null)
            return null;
        DoublyNode curr = head;
        while (curr.next != null){
            curr = curr.next;
        }
        curr.prev.next = null;
        return head;
    }

    private static DoublyNode deleteFromBeginning(DoublyNode head) {
        if(head == null)
            return null;
        DoublyNode newHead= head.next;
        if(newHead != null){
            newHead.prev = null;
        }
    return newHead;
    }
}
