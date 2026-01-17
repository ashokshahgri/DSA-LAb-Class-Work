class DLLNode {
    int data;
    DLLNode prev;
    DLLNode next;

    DLLNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DoublyLinkedList {
    DLLNode head;

    public void addLast(int data) {
        DLLNode newNode = new DLLNode(data);
        if (head == null) {
            head = newNode;
            return;
        }
        DLLNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        newNode.prev = current;
    }

    public void printForward() {
        DLLNode current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void deleteByValue(int value) {
        DLLNode current = head;
        while (current != null) {
            if (current.data == value) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                }
                return;
            }
            current = current.next;
        }
    }

    public void deleteAfterValue(int value) {
        DLLNode current = head;
        while (current != null) {
            if (current.data == value && current.next != null) {
                DLLNode toDelete = current.next;
                current.next = toDelete.next;
                if (toDelete.next != null) {
                    toDelete.next.prev = current;
                }
                return;
            }
            current = current.next;
        }
    }

    public void deleteBeforeValue(int value) {
        DLLNode current = head;
        while (current != null) {
            if (current.data == value && current.prev != null) {
                DLLNode toDelete = current.prev;
                if (toDelete.prev != null) {
                    toDelete.prev.next = current;
                } else {
                    head = current;
                }
                current.prev = toDelete.prev;
                return;
            }
            current = current.next;
        }
    }

    public void reverse() {
        DLLNode current = head;
        DLLNode temp = null;
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        if (temp != null) {
            head = temp.prev;
        }
    }
}

public class DoublyLL {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        int[] values = {5, 10, 15, 20, 25};
        for (int val : values) {
            dll.addLast(val);
        }
        System.out.print("Original: ");
        dll.printForward();

        dll.deleteByValue(15);
        System.out.print("After delete by value 15: ");
        dll.printForward();

        dll.deleteAfterValue(10);
        System.out.print("After delete after 10: ");
        dll.printForward();

        dll.deleteBeforeValue(25);
        System.out.print("After delete before 25: ");
        dll.printForward();

        dll.reverse();
        System.out.print("Reversed: ");
        dll.printForward();
    }
}