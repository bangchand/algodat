package algodat.linkedlist;

public class CircularDoublyLinkedList {
    private DoubleNode head;
    private DoubleNode tail;
    private int length;

    public CircularDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public CircularDoublyLinkedList(Object value) {
        DoubleNode newNode = new DoubleNode(value);
        newNode.setNext(newNode);
        newNode.setPrev(newNode);
        this.head = newNode;
        this.tail = newNode;
        this.length = 1;
    }

    public void append(Object value) {
        DoubleNode newNode = new DoubleNode(value);
        if (length == 0) {
            newNode.setNext(newNode);
            newNode.setPrev(newNode);
            head = newNode;
            tail = newNode;
        } else {
            newNode.setPrev(tail);
            newNode.setNext(head);
            tail.setNext(newNode);
            head.setPrev(newNode);
            tail = newNode;
        }
        length++;
    }

    public void prepend(Object value) {
        DoubleNode newNode = new DoubleNode(value);
        if (length == 0) {
            newNode.setNext(newNode);
            newNode.setPrev(newNode);
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            newNode.setPrev(tail);
            head.setPrev(newNode);
            tail.setNext(newNode);
            head = newNode;
        }
        length++;
    }

    public DoubleNode removeFirst() {
        if (length == 0) return null;
        DoubleNode temp = head;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            head.setPrev(tail);
            tail.setNext(head);
        }
        temp.setPrev(null);
        temp.setNext(null);
        length--;
        return temp;
    }

    public DoubleNode removeLast() {
        if (length == 0) return null;
        DoubleNode temp = tail;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.getPrev();
            tail.setNext(head);
            head.setPrev(tail);
        }
        temp.setPrev(null);
        temp.setNext(null);
        length--;
        return temp;
    }

    public DoubleNode get(int index) {
        if (index < 0 || index >= length) return null;
        DoubleNode temp;
        if (index < length / 2) {
            temp = head;
            for (int i = 0; i < index; i++) {
                temp = temp.getNext();
            }
        } else {
            temp = tail;
            for (int i = length - 1; i > index; i--) {
                temp = temp.getPrev();
            }
        }
        return temp;
    }

    public boolean set(int index, Object value) {
        DoubleNode temp = get(index);
        if (temp != null) {
            temp.setValue(value);
            return true;
        }
        return false;
    }

    public boolean insert(int index, Object value) {
        if (index < 0 || index > length) return false;
        if (index == 0) {
            prepend(value);
            return true;
        }
        if (index == length) {
            append(value);
            return true;
        }
        DoubleNode after = get(index);
        DoubleNode before = after.getPrev();
        DoubleNode newNode = new DoubleNode(value);
        newNode.setPrev(before);
        newNode.setNext(after);
        before.setNext(newNode);
        after.setPrev(newNode);
        length++;
        return true;
    }

    public DoubleNode remove(int index) {
        if (index < 0 || index >= length) return null;
        if (index == 0) return removeFirst();
        if (index == length - 1) return removeLast();

        DoubleNode temp = get(index);
        temp.getPrev().setNext(temp.getNext());
        temp.getNext().setPrev(temp.getPrev());
        temp.setPrev(null);
        temp.setNext(null);
        length--;
        return temp;
    }

    public DoubleNode getHead() {
        return head;
    }

    public DoubleNode getTail() {
        return tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void printList() {
        if (length == 0) {
            System.out.println("(empty)");
            return;
        }
        DoubleNode current = head;
        do {
            System.out.print(current.getValue() + " <-> ");
            current = current.getNext();
        } while (current != head);
        System.out.println("(head: " + head.getValue() + ")");
    }

    public void printReverse() {
        if (length == 0) {
            System.out.println("(empty)");
            return;
        }
        DoubleNode current = tail;
        do {
            System.out.print(current.getValue() + " <-> ");
            current = current.getPrev();
        } while (current != tail);
        System.out.println("(tail: " + tail.getValue() + ")");
    }
}
