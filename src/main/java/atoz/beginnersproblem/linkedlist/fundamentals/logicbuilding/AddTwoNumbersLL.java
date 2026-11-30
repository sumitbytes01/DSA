package atoz.beginnersproblem.linkedlist.fundamentals.logicbuilding;

import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.LinkedListCustom;
import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.Node;
import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.TraversalInLinkedList;

import java.util.ArrayList;
import java.util.List;

public class AddTwoNumbersLL {
    static void main() {
        Node head1 = LinkedListCustom.createLinkedList1();
        Node head2 = LinkedListCustom.createLinkedList2();

        List<Integer> l1 = getNumber(head1);
        System.out.println(l1);
        List<Integer> l2 = getNumber(head2);
        System.out.println(l2);

        Node newHead = addAndGetLL(l1, l2);
        TraversalInLinkedList.printLinkedListRecursive(newHead);
        System.out.println("---------------------------------");

        // without extra space
        Node h1 = LinkedListCustom.createLinkedList1();
        Node h2 = LinkedListCustom.createLinkedList2();
        Node answer = withoutExtraSpace(h1, h2);
        TraversalInLinkedList.printLinkedListRecursive(answer);
    }

    private static Node withoutExtraSpace(Node h1, Node h2) {
        int carry = 0;
        Node dummy = new Node(0,null);
        Node tail = dummy;
        while(h1 != null || h2 != null || carry>0){
            int sum = 0;
            sum = carry;

            if(h1 != null){
                sum = sum + h1.data;
                h1 = h1.next;
            }

            if(h2 != null){
                sum = sum + h2.data;
                h2 = h2.next;
            }

            int digit = sum%10;
            carry = sum/10;

            tail.next = new Node(digit, null);
            tail = tail.next;
        }
    return dummy.next;
    }

    private static Node addAndGetLL(List<Integer> l1, List<Integer> l2) {
        int i = 0;
        int j = 0;
        int carry = 0;
        // Dummy node helps in easy answer-list construction.
        Node dummy = new Node(0, null);
        Node tail = dummy;
        while (i < l1.size() || j < l2.size() || carry > 0) {
            int sum = carry;
            if (i < l1.size()) {
                sum = sum + l1.get(i);
                i++;
            }
            if (j < l2.size()) {
                sum = sum + l2.get(j);
                j++;
            }

            int digit = sum%10;
            carry = sum/10;
            tail.next = new Node(digit, null);
            tail = tail.next;
        }
    return dummy.next;
    }

    private static List<Integer> getNumber(Node head) {
        List<Integer> list = new ArrayList<>();
        Node current = head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }
}
