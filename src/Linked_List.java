

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void removeFirst() {
        if (head == null) return;
        head = head.next;
    }

    public void removeLast() {
        if (head == null) return;
        if (head.next == null) {
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public int search(int target) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data == target) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    public void deleteGreaterThan(int value) {
        while (head != null && head.data > value) {
            head = head.next;
        }
        if (head == null) return;
        Node current = head;
        while (current.next != null) {
            if (current.next.data > value) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
    }
}

public class Linked_List {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Build list
        list.addLast(1);
        list.addLast(5);
        list.addLast(7);
        list.addLast(3);
        list.addLast(8);
        list.addLast(2);
        list.addLast(3);

        System.out.print("Original List: ");
        list.printList();

        System.out.println("Size: " + list.size());

        int target = 7;
        int index = list.search(target);
        if (index != -1) {
            System.out.println("Found " + target + " at index " + index);
        } else {
            System.out.println(target + " not found");
        }

        list.removeFirst();
        list.removeLast();
        System.out.print("After remove first and last: ");
        list.printList();

        list.deleteGreaterThan(5);
        System.out.print("After delete greater than 5: ");
        list.printList();

        list.addFirst(0);
        System.out.print("After add first 0: ");
        list.printList();
    }
}