class QueueArray {
    int[] arr;
    int front;
    int rear;
    int capacity;

    public QueueArray(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;
    }

    public void enqueue(int data) {
        if (rear == capacity - 1) return;
        arr[++rear] = data;
    }

    public int dequeue() {
        if (rear < front) return -1;
        return arr[front++];
    }

    public int findMax() {
        if (rear < front) return -1;
        int max = arr[front];
        for (int i = front + 1; i <= rear; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }

    public int sum() {
        if (rear < front) return 0;
        int sum = 0;
        for (int i = front; i <= rear; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public int count() {
        if (rear < front) return 0;
        return rear - front + 1;
    }

    public void printQueue() {
        if (rear < front) return;
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class Queue{
    public static void main(String[] args) {
        QueueArray queue = new QueueArray(5);
        queue.enqueue(1);
        queue.enqueue(3);
        queue.enqueue(2);

        System.out.print("Queue: ");
        queue.printQueue();

        System.out.println("Max: " + queue.findMax());
        System.out.println("Sum: " + queue.sum());
        System.out.println("Count: " + queue.count());
    }
}