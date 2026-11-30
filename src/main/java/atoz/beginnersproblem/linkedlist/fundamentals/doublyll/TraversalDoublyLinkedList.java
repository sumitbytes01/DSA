package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.Node;

public class TraversalDoublyLinkedList {
    static void main() {
        DoublyNode head = DoublyLinkedListCustom.createLinkedList(false);
        DoublyNode current = head;
        forwardTraversal(current);
        System.out.println("============");
        recursiveForwardTraversal(current);
        System.out.println("============");
        DoublyNode tail = DoublyLinkedListCustom.createLinkedList(true);
        backwardTraversal(tail);
    }

    public static void recursiveForwardTraversal(DoublyNode current) {
        if(current == null)
            return;
        System.out.println(current.data);
        recursiveForwardTraversal(current.next);
    }

    private static void forwardTraversal(DoublyNode current) {
        while (current !=null){
            System.out.println(current.data);
            current = current.next;
        }
    }

    public static void backwardTraversal(DoublyNode last) {
        while (last !=null){
            System.out.println(last.data);
            last = last.prev;
        }
    }
}
