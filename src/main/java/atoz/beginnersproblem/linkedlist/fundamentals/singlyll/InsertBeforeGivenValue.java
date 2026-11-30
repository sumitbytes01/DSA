package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class InsertBeforeGivenValue {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        TraversalInLinkedList.printLinkedListRecursive(head);
        System.out.println("-------------------------------");

        head = insertBeforeGivenValue(5, head);
        TraversalInLinkedList.printLinkedListRecursive(head);
    }

    private static Node insertBeforeGivenValue(int val, Node head) {
        if(head == null)
            return null;
        Node newNode = new Node(7, null);
        if(head.data == val){
            newNode.next = head;
            return newNode;
        }
        Node curr = head;
        while (curr.next != null){
            if(curr.next.data == val){
                Node temp = curr.next;
                curr.next = newNode;
                newNode.next = temp;
                return head;
            }
            curr = curr.next;
        }
    return head;
    }
}
