public class SortStackRecursion {
    static class Stack {
        int[] arr;
        int top;

        Stack(int size) {
            arr = new int[size];
            top = -1;
        }

        boolean isEmpty() {
            return top == -1;
        }

        void push(int x) {
            arr[++top] = x;
        }

        int pop() {
            return arr[top--];
        }

        int peek() {
            return arr[top];
        }
    }

    public static void sortedInsert(Stack s, int element) {
        if (s.isEmpty() || element > s.peek()) {
            s.push(element);
            return;
        }
        int temp = s.pop();
        sortedInsert(s, element);
        s.push(temp);
    }

    public static void sortStack(Stack s) {
        if (!s.isEmpty()) {
            int temp = s.pop();
            sortStack(s);
            sortedInsert(s, temp);
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack(10);
        s.push(30);
        s.push(-5);
        s.push(18);
        s.push(14);
        s.push(-3);

        sortStack(s);

        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }
}
