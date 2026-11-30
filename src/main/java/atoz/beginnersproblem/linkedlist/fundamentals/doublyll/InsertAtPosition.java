package atoz.beginnersproblem.linkedlist.fundamentals.doublyll;

public class InsertAtPosition {
    static void main() {
        DoublyNode head = DoublyLinkedListCustom.createLinkedList(false);
        head = insertAtPosition(3, head);
        TraversalDoublyLinkedList.recursiveForwardTraversal(head);
    }

    private static DoublyNode insertAtPosition(int pos, DoublyNode head) {
        DoublyNode newNode = new DoublyNode(7, null, null);
        if(pos<1)
            return head;
        if(head == null)
            return pos==1?newNode:head;
        if(pos == 1){
            newNode.next = head;
            head.prev = newNode;
            return newNode;
        }
        DoublyNode curr = head;
        for(int i =  1; i<pos-1 && curr!=null; i++){
            curr = curr.next;
        }
        if(curr == null)
            return head;
        DoublyNode temp = curr.next;
        curr.next = newNode;
        newNode.prev = curr;
        newNode.next = temp;
        if(temp != null)
            temp.prev = newNode;
    return head;
    }
}
