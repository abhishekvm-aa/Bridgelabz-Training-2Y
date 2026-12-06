public class LongestConsecutiveSequence {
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

    public static int longestConsecutive(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            add(nums[i]);
        }

        int longest = 0;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (!contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                if (currentStreak > longest) {
                    longest = currentStreak;
                }
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest Consecutive Length: " + longestConsecutive(nums));
    }
}
