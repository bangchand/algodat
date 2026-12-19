public class CircularSinglyLinkedListMain {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("Circular Singly Linked List Demo");
        System.out.println("==============================================");
        CircularSinglyLinkedList list = new CircularSinglyLinkedList("B");
        System.out.print("Init('B')          : ");
        list.printList();
        System.out.println("tail.next == head  : " + (list.getTail().getNext() == list.getHead()));

        list.append("C");
        list.append("D");
        list.prepend("A");
        System.out.print("After append/prep  : ");
        list.printList();

        list.insert(2, "X");
        System.out.print("After insert(2, X) : ");
        list.printList();

        System.out.println("get(2)             : " + list.get(2).getValue());
        list.set(2, "Y");
        System.out.print("After set(2, Y)    : ");
        list.printList();

        System.out.println("remove(2)          : " + list.remove(2).getValue());
        System.out.println("removeFirst()      : " + list.removeFirst().getValue());
        System.out.println("removeLast()       : " + list.removeLast().getValue());
        System.out.print("Current list       : ");
        list.printList();
        System.out.println("tail.next == head  : " + (list.getTail().getNext() == list.getHead()));

        // Remove remaining elements down to empty
        System.out.println("removeFirst()      : " + list.removeFirst().getValue());
        System.out.println("removeLast()       : " + list.removeLast().getValue());
        System.out.print("After emptying     : ");
        list.printList();
        System.out.println("isEmpty()          : " + list.isEmpty());
    }
}
