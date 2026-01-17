class StackArray {
    int[] arr;
    int top;
    int capacity;

    public StackArray(int capacity) {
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

    public int sum() {
        int sum = 0;
        for (int i = 0; i <= top; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public double average() {
        if (top == -1) return 0;
        return (double) sum() / (top + 1);
    }

    public void reverse() {
        int[] temp = new int[capacity];
        int tempTop = -1;
        while (top != -1) {
            temp[++tempTop] = pop();
        }
        for (int i = 0; i <= tempTop; i++) {
            push(temp[i]);
        }
    }

    public boolean isPalindrome() {
        int[] temp = new int[capacity];
        int tempTop = -1;
        int originalTop = top;
        // Copy to temp
        for (int i = 0; i <= top; i++) {
            temp[i] = arr[i];
        }
        tempTop = top;
        // Compare without popping original
        int start = 0;
        int end = top;
        while (start < end) {
            if (arr[start] != arr[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public void printStack() {
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class Stack {
    public static void main(String[] args) {
        StackArray stack = new StackArray(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(2);
        stack.push(1);

        System.out.print("Stack: ");
        stack.printStack();

        System.out.println("Sum: " + stack.sum());
        System.out.println("Average: " + stack.average());
        System.out.println("Is Palindrome: " + stack.isPalindrome());

        stack.reverse();
        System.out.print("Reversed Stack: ");
        stack.printStack();
    }
}