package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class InsertionInLinkedList {
    static void main() {
        // at the beginning
        Node newHead = insertionAtTheBeginning(LinkedListCustom.createLinkedList(), 8);
        TraversalInLinkedList.printLinkedListRecursive(newHead);
        System.out.println("--------------");

        // at the end
        newHead = insertionAtTheEnd(LinkedListCustom.createLinkedList(), 8);
        TraversalInLinkedList.printLinkedListRecursive(newHead);
        System.out.println("--------------");

        // at a specific position
        newHead = insertionAtASpecificPosition(LinkedListCustom.createLinkedList(), 3);
        TraversalInLinkedList.printLinkedListRecursive(newHead);
    }

    private static Node insertionAtASpecificPosition(Node head, int pos) {
        Node newNode = new Node(8, null);
        if (pos == 1) {
            newNode.next = head;
            return newNode;
        }
        Node current = head;
        for(int i = 1; i<pos-1 && current!=null; i++){
            current = current.next;
        }
        if(current == null)
            return head;

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }

    private static Node insertionAtTheEnd(Node head, int num) {
        Node newNode = new Node(num, null);
        if (head == null) {
            return newNode;
        }
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
        return head;
    }

    private static Node insertionAtTheBeginning(Node head, int num) {
        Node newNode = new Node(num, null);
        newNode.next = head;
        return newNode;
    }
}
