package atoz.beginnersproblem.linkedlist.fundamentals.logicbuilding;

import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.LinkedListCustom;
import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.Node;
import atoz.beginnersproblem.linkedlist.fundamentals.singlyll.TraversalInLinkedList;

import java.util.ArrayList;
import java.util.List;

public class SegregateOddEven {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        head = segregateOddEvenBrute(head);
        TraversalInLinkedList.printLinkedListRecursive(head);
    }

    private static Node segregateOddEvenBrute(Node head) {
        List<Integer> evenList = new ArrayList<>();
        List<Integer> oddList = new ArrayList<>();
        int idx = 1;
        Node curr = head;
        while (curr != null){
            if(idx %2 == 0){
                evenList.add(curr.data);
            }
            else
                oddList.add(curr.data);
            curr = curr.next;
            idx+=1;
        }
        curr = head;
        for(int num: oddList){
            curr.data = num;
            curr = curr.next;
        }
        for(int num: evenList){
            curr.data = num;
            curr = curr.next;
        }
    return head;
    }

    private static Node segregateOddEven(Node head) {
        Node oddNode = head;
        Node evenNode = head;
        int idx = 1;
        while(evenNode!= null){
            if(idx%2 == 0){
                break;
            }
            evenNode = evenNode.next;
        }

        while(oddNode!= null){
            if(oddNode.data%2 != 0){
                break;
            }
            evenNode= evenNode.next;
        }

        if(evenNode == null || oddNode == null)
            return head;

    return null;
    }
}
