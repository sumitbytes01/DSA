package atoz.beginnersproblem.linkedlist.fundamentals.singlyll;

public class SearchIfTheKeyExistsInTheList {
    static void main() {
        Node head = LinkedListCustom.createLinkedList();
        System.out.println(checkIfKeyIsPresent(head, 3));
        System.out.println(checkIfKeyIsPresent(head, 4));
        System.out.println(checkIfKeyIsPresent(head, 7));
    }

    private static boolean checkIfKeyIsPresent(Node head, int data) {
        if(head == null)
            return false;
        Node current = head;
        while (current != null){
            if(current.data == data)
                return true;
            current = current.next;
        }
        return false;
    }
}
