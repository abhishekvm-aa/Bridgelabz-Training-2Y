public class ZeroSumSubarrays {
    static class Entry {
        int sum;
        int index;
        Entry next;

        Entry(int sum, int index) {
            this.sum = sum;
            this.index = index;
        }
    }

    static Entry[] table = new Entry[1009];

    static int hash(int key) {
        int h = key % 1009;
        return h < 0 ? h + 1009 : h;
    }

    static void insert(int sum, int index) {
        int idx = hash(sum);
        Entry newNode = new Entry(sum, index);
        newNode.next = table[idx];
        table[idx] = newNode;
    }

    public static void findZeroSumSubarrays(int[] arr) {
        int sum = 0;
        insert(0, -1);

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            int idx = hash(sum);
            Entry curr = table[idx];
            while (curr != null) {
                if (curr.sum == sum) {
                    System.out.println("Subarray found from index " + (curr.index + 1) + " to " + i);
                }
                curr = curr.next;
            }
            insert(sum, i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        findZeroSumSubarrays(arr);
    }
}
