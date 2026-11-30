package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

import java.util.ArrayList;
import java.util.List;

public class ModifyLinkedList {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        bruteForce(head);
        TraversalInLinkedList.printLinkedListRecursive(head);
        System.out.println("------------------");
        head = LinkedListCustom.createLinkedList();
        fastSlowPointerApproach(head);
        TraversalInLinkedList.printLinkedListRecursive(head);
    }

    private static Node fastSlowPointerApproach(Node head) {
        Node slowPointer = head;
        Node fastPointer = head;

        // reach midway
        while(fastPointer.next!= null && fastPointer.next.next!= null){
            slowPointer = slowPointer.next;
            fastPointer = fastPointer.next.next;
        }

        Node secondHalf = slowPointer.next;
        slowPointer.next = null;

        // reverse the second half
        secondHalf = reverseLL(secondHalf);

        Node first = head;
        Node second = secondHalf;
        while (first!= null && second!=null){
            int val1 = first.data;
            int val2 = second.data;
            first.data = val2-val1;
            second.data = val1;
            first = first.next;
            second = second.next;
        }
        slowPointer.next = reverseLL(secondHalf);
        return head;
    }

    private static Node reverseLL(Node midway) {
        Node curr = midway;
        Node prev = null;
        Node temp = null;
        while (curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

    private static void bruteForce(Node head) {
        List<Integer> list = new ArrayList<>();
        for(Node curr = head; curr != null; curr = curr.next){
            list.add(curr.data);
        }
        int l = 0;
        int r = list.size()-1;
        while (l<r){
            int value = list.get(l);
            list.set(l, list.get(r) - value);
            list.set(r, value);
            l++;
            r--;
        }

        Node curr = head;
        for(int val: list){
            curr.data = val;
            curr = curr.next;
        }
    }
}
