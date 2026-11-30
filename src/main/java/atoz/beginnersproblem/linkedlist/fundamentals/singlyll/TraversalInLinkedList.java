package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class TraversalInLinkedList {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        Node current = head;
        printLinkedList(current);
        System.out.println("============");
        printLinkedListRecursive(current);
    }

    public static void printLinkedListRecursive(Node current) {
        if(current == null)
            return;
        System.out.println(current.data);
        printLinkedListRecursive(current.next);
    }

    private static void printLinkedList(Node current) {
        while (current !=null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}
