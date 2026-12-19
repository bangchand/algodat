package algodat.demo;

import algodat.linkedlist.Book;
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. Singly Linked List (Book Catalog)");
        System.out.println("==============================================");
        LinkedList listBuku = new SinglyLinkedList();
        listBuku.append(new Book("Laskar Pelangi", 100));
        listBuku.append(new Book("Bumi Manusia", 350));
        listBuku.append(new Book("Filosofi Teras", 280));

        System.out.println("Daftar buku:");
        listBuku.printList();
        System.out.println("Jumlah buku: " + listBuku.getLength());

        Node n = listBuku.get(1);
        if (n != null) {
            Book b = (Book) n.getValue();
            System.out.println("Index 1    : " + b.getTitle() + " - " + b.getPage() + " halaman");
        }

        listBuku.removeFirst();
        System.out.print("After removeFirst: ");
        listBuku.printList();

        System.out.println("\n==============================================");
        System.out.println("2. Circular Singly Linked List");
        System.out.println("==============================================");
        CircularSinglyLinkedList csll = new CircularSinglyLinkedList("B");
        System.out.print("Init('B')          : ");
        csll.printList();
        System.out.println("tail.next == head  : " + (csll.getTail().getNext() == csll.getHead()));

        csll.append("C");
        csll.append("D");
        csll.prepend("A");
        csll.insert(2, "X");
        System.out.print("After insert(2, X) : ");
        csll.printList();

        System.out.println("get(2)             : " + csll.get(2).getValue());
        csll.set(2, "Y");
        System.out.print("After set(2, Y)    : ");
        csll.printList();

        System.out.println("remove(2)          : " + csll.remove(2).getValue());
        System.out.println("removeFirst()      : " + csll.removeFirst().getValue());
        System.out.println("removeLast()       : " + csll.removeLast().getValue());
        System.out.print("Current list       : ");
        csll.printList();
        System.out.println("tail.next == head  : " + (csll.getTail().getNext() == csll.getHead()));

        csll.removeFirst();
        csll.removeLast();
        System.out.print("After emptying     : ");
        csll.printList();
        System.out.println("isEmpty()          : " + csll.isEmpty());

        System.out.println("\n==============================================");
        System.out.println("3. Doubly Linked List");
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
        System.out.println("4. Circular Doubly Linked List");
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

        cdll.removeFirst();
        cdll.removeLast();
        System.out.print("After emptying     : ");
        cdll.printList();
        System.out.println("isEmpty()          : " + cdll.isEmpty());
    }
}
