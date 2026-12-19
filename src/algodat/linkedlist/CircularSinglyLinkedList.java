package algodat.linkedlist;

public class CircularSinglyLinkedList extends LinkedList {
    public CircularSinglyLinkedList() {
        super();
    }

    public CircularSinglyLinkedList(Object value) {
        super(value);
        tail.setNext(head);
    }

    @Override
    public void append(Object value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
            tail.setNext(head);
        } else {
            tail.setNext(newNode);
            tail = newNode;
            tail.setNext(head);
        }
        length++;
    }

    @Override
    public void prepend(Object value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
            tail.setNext(head);
        } else {
            newNode.setNext(head);
            head = newNode;
            tail.setNext(head);
        }
        length++;
    }

    @Override
    public Node removeFirst() {
        if (length == 0) return null;
        Node temp = head;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            tail.setNext(head);
        }
        temp.setNext(null);
        length--;
        return temp;
    }

    @Override
    public Node removeLast() {
        if (length == 0) return null;
        Node temp = tail;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            Node pre = head;
            while (pre.getNext() != tail) {
                pre = pre.getNext();
            }
            tail = pre;
            tail.setNext(head);
        }
        temp.setNext(null);
        length--;
        return temp;
    }

    @Override
    public Node get(int index) {
        if (index < 0 || index >= length) return null;
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.getNext();
        }
        return temp;
    }

    @Override
    public boolean set(int index, Object value) {
        Node temp = get(index);
        if (temp != null) {
            temp.setValue(value);
            return true;
        }
        return false;
    }

    @Override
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
        Node newNode = new Node(value);
        Node prev = get(index - 1);
        newNode.setNext(prev.getNext());
        prev.setNext(newNode);
        length++;
        return true;
    }

    @Override
    public Node remove(int index) {
        if (index < 0 || index >= length) return null;
        if (index == 0) return removeFirst();
        if (index == length - 1) return removeLast();

        Node prev = get(index - 1);
        Node temp = prev.getNext();
        prev.setNext(temp.getNext());
        temp.setNext(null);
        length--;
        return temp;
    }

    @Override
    public void printList() {
        if (length == 0) {
            System.out.println("(empty)");
            return;
        }
        Node current = head;
        do {
            System.out.print(current.getValue() + " -> ");
            current = current.getNext();
        } while (current != head);
        System.out.println("(head: " + head.getValue() + ")");
    }
}
