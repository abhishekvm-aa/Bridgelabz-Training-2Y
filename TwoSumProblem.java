public class TwoSumProblem {
    static class Entry {
        int key;
        int index;
        Entry next;

        Entry(int key, int index) {
            this.key = key;
            this.index = index;
        }
    }

    static Entry[] table = new Entry[1009];

    static int hash(int key) {
        int h = key % 1009;
        return h < 0 ? h + 1009 : h;
    }

    static int get(int key) {
        int idx = hash(key);
        Entry curr = table[idx];
        while (curr != null) {
            if (curr.key == key) {
                return curr.index;
            }
            curr = curr.next;
        }
        return -1;
    }

    static void put(int key, int index) {
        int idx = hash(key);
        Entry newNode = new Entry(key, index);
        newNode.next = table[idx];
        table[idx] = newNode;
    }

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            int foundIndex = get(complement);
            if (foundIndex != -1) {
                return new int[]{foundIndex, i};
            }
            put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
    }
}
