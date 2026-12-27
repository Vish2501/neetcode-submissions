class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int total = 0;
        int n = height.length;
        for (int i = 0; i < n; i++) {
            int leftMax = height[i];
            int rightMax = height[i];

            // find max of everything left of i (including i, doesn't matter)
            // find max of everything right of i
            for (int j = 0; j < i; j++) {
                leftMax = Math.max(leftMax, height[j]);
            }
            for (int j = i + 1; j < n; j++) {
                rightMax = Math.max(rightMax, height[j]);
            }
            // apply the formula, add to total
            total += Math.min(leftMax, rightMax) - height[i];

        }
        return total;
    }
}
