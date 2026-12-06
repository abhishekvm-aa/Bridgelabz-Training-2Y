public class SlidingWindowMaximum {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        if (n == 0 || k <= 0) {
            return new int[0];
        }
        int[] result = new int[n - k + 1];
        int[] deque = new int[n];
        int front = 0;
        int rear = -1;
        int resIndex = 0;

        for (int i = 0; i < n; i++) {
            if (front <= rear && deque[front] < i - k + 1) {
                front++;
            }
            while (front <= rear && nums[deque[rear]] < nums[i]) {
                rear--;
            }
            deque[++rear] = i;
            if (i >= k - 1) {
                result[resIndex++] = nums[deque[front]];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] res = maxSlidingWindow(nums, k);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }
}
