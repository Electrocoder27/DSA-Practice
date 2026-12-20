class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long total = 0;

        // Calculate contribution as maximum
        total += calculateContribution(nums, n, true);

        // Calculate contribution as minimum and subtract
        total -= calculateContribution(nums, n, false);

        return total;
    }

    private long calculateContribution(int[] nums, int n, boolean isMax) {
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();

        // Left pass
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && (
                isMax ? nums[stack.peek()] < nums[i] : nums[stack.peek()] > nums[i]
            )) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                left[i] = i + 1;
            } else {
                left[i] = i - stack.peek();
            }
            stack.push(i);
        }

        // Clear the stack for right pass
        stack.clear();

        // Right pass
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && (
                isMax ? nums[stack.peek()] <= nums[i] : nums[stack.peek()] >= nums[i]
            )) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                right[i] = n - i;
            } else {
                right[i] = stack.peek() - i;
            }
            stack.push(i);
        }

        // Compute total contribution
        long contribution = 0;
        for (int i = 0; i < n; i++) {
            contribution += (long) nums[i] * left[i] * right[i];
        }

        return contribution;
    }
}
