public class QueueUsingStacks {
    static class MyQueue {
        int[] stack1;
        int[] stack2;
        int top1;
        int top2;
        int capacity;

        MyQueue(int capacity) {
            this.capacity = capacity;
            stack1 = new int[capacity];
            stack2 = new int[capacity];
            top1 = -1;
            top2 = -1;
        }

        public void enqueue(int x) {
            if (top1 == capacity - 1) {
                System.out.println("Queue Overflow");
                return;
            }
            stack1[++top1] = x;
        }

        public int dequeue() {
            if (top1 == -1 && top2 == -1) {
                System.out.println("Queue Underflow");
                return -1;
            }
            if (top2 == -1) {
                while (top1 != -1) {
                    stack2[++top2] = stack1[top1--];
                }
            }
            return stack2[top2--];
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue(10);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        q.enqueue(40);
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
    }
}
