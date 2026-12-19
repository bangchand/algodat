public class DoublyLinkedListMain {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. Doubly Linked List (Completed)");
        System.out.println("==============================================");
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.append("B");
        dll.append("D");
        dll.prepend("A");
        dll.insert(2, "C");
        dll.insert(4, "E");

        System.out.print("Forward            : ");
        dll.printList();
        System.out.print("Reverse            : ");
        dll.printReverse();

        System.out.println("get(1)             : " + dll.get(1).getValue());
        System.out.println("get(3)             : " + dll.get(3).getValue());
        dll.set(2, "X");
        System.out.print("After set(2, X)    : ");
        dll.printList();

        System.out.println("remove(2)          : " + dll.remove(2).getValue());
        System.out.println("removeFirst()      : " + dll.removeFirst().getValue());
        System.out.println("removeLast()       : " + dll.removeLast().getValue());
        System.out.print("Forward            : ");
        dll.printList();
        System.out.print("Reverse            : ");
        dll.printReverse();

        System.out.println("\n==============================================");
        System.out.println("2. Circular Doubly Linked List");
        System.out.println("==============================================");
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList("B");
        System.out.print("Init('B')          : ");
        cdll.printList();
        System.out.println("tail.next == head  : " + (cdll.getTail().getNext() == cdll.getHead()));
        System.out.println("head.prev == tail  : " + (cdll.getHead().getPrev() == cdll.getTail()));

        cdll.append("C");
        cdll.append("D");
        cdll.prepend("A");
        cdll.insert(2, "X");
        System.out.print("Forward            : ");
        cdll.printList();
        System.out.print("Reverse            : ");
        cdll.printReverse();

        System.out.println("get(2)             : " + cdll.get(2).getValue());
        cdll.set(2, "Y");
        System.out.print("After set(2, Y)    : ");
        cdll.printList();

        System.out.println("remove(2)          : " + cdll.remove(2).getValue());
        System.out.println("removeFirst()      : " + cdll.removeFirst().getValue());
        System.out.println("removeLast()       : " + cdll.removeLast().getValue());
        System.out.print("Forward            : ");
        cdll.printList();
        System.out.print("Reverse            : ");
        cdll.printReverse();
        System.out.println("tail.next == head  : " + (cdll.getTail().getNext() == cdll.getHead()));
        System.out.println("head.prev == tail  : " + (cdll.getHead().getPrev() == cdll.getTail()));

        // Remove remaining elements down to empty
        System.out.println("removeFirst()      : " + cdll.removeFirst().getValue());
        System.out.println("removeLast()       : " + cdll.removeLast().getValue());
        System.out.print("After emptying     : ");
        cdll.printList();
        System.out.println("isEmpty()          : " + cdll.isEmpty());
    }
}
