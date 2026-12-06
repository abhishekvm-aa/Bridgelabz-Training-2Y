public class PairWithGivenSum {
    static class Node {
        int key;
        Node next;

        Node(int key) {
            this.key = key;
        }
    }

    static Node[] table = new Node[1009];

    static int hash(int key) {
        int h = key % 1009;
        return h < 0 ? h + 1009 : h;
    }

    static boolean contains(int key) {
        int idx = hash(key);
        Node curr = table[idx];
        while (curr != null) {
            if (curr.key == key) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    static void add(int key) {
        if (!contains(key)) {
            int idx = hash(key);
            Node newNode = new Node(key);
            newNode.next = table[idx];
            table[idx] = newNode;
        }
    }

    public static boolean hasPairWithSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (contains(complement)) {
                System.out.println("Pair found: (" + complement + ", " + arr[i] + ")");
                return true;
            }
            add(arr[i]);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {0, -1, 2, -3, 1};
        int target = -2;
        if (!hasPairWithSum(arr, target)) {
            System.out.println("No pair found");
        }
    }
}
