package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class DeletionInLinkedList {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        Node newHead = deleteAtTheBeginning(head);
        TraversalInLinkedList.printLinkedListRecursive(newHead);

        System.out.println("--------------");

        head = LinkedListCustom.createLinkedList();
        newHead = deleteAtTheEnd(head);
        TraversalInLinkedList.printLinkedListRecursive(newHead);

        System.out.println("--------------");

        head = LinkedListCustom.createLinkedList();
        newHead = deleteAtSpecificPosition(head, 3);
        TraversalInLinkedList.printLinkedListRecursive(newHead);
    }

    private static Node deleteAtSpecificPosition(Node head, int pos) {
        if(head == null || pos <0)
            return null;
        if(pos == 1)
            return head.next;
        Node current = head;
        for (int i = 1; i < pos-1 && current != null; i++) {
            current = current.next;
        }
        if(current == null || current.next == null)
            return head;
        current.next = current.next.next;
        return head;
    }

    private static Node deleteAtTheEnd(Node head) {
        if(head == null || head.next == null)
            return null;
        Node current = head;
        while(current.next.next != null)
            current = current.next;
        current.next = null;
        return head;
    }

    private static Node deleteAtTheBeginning(Node head) {
        if(head == null)
            return null;
        else
            return head.next;
    }
}
