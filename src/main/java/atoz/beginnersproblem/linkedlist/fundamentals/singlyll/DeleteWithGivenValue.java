package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class DeleteWithGivenValue {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        TraversalInLinkedList.printLinkedListRecursive(head);
        System.out.println("------------------");
        head = deleteNodeWithValue(4, head);
        TraversalInLinkedList.printLinkedListRecursive(head);
    }

    private static Node deleteNodeWithValue(int val, Node head) {
        if(head == null)
            return null;
        if(val == head.data) {
            head = head.next;
            return head;
        }
        Node current = head;
        while (current.next != null){
            if(current.next.data == val){
                current.next = current.next.next;
                return head;
            }
            current = current.next;
        }
    return head;
    }
}
