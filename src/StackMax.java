class StackArr {
    int[] arr;
    int top;
    int capacity;

    public StackArr(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        top = -1;
    }

    public void push(int data) {
        if (top == capacity - 1) return;
        arr[++top] = data;
    }

    public int pop() {
        if (top == -1) return -1;
        return arr[top--];
    }

    public int findMax() {
        if (top == -1) return -1;
        int max = arr[0];
        for (int i = 1; i <= top; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }
}

public class StackMax {
    public static void main(String[] args) {
        StackArray stack = new StackArray(5);
        stack.push(1);
        stack.push(3);
        stack.push(2);
        System.out.println("Max: " + stack.findMax());
    }
}