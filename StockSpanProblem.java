public class StockSpanProblem {
    public static int[] calculateSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        int[] stack = new int[n];
        int top = -1;

        stack[++top] = 0;
        span[0] = 1;

        for (int i = 1; i < n; i++) {
            while (top != -1 && prices[stack[top]] <= prices[i]) {
                top--;
            }
            span[i] = (top == -1) ? (i + 1) : (i - stack[top]);
            stack[++top] = i;
        }
        return span;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] span = calculateSpan(prices);
        for (int i = 0; i < span.length; i++) {
            System.out.print(span[i] + " ");
        }
    }
}
