
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.max(left[n - 2], right[1]) + 1;

        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];

            int curr = Math.max(left[i - 1], right[i + 1]) + 1;

            if (diff % 2 == 0) {
                int d = diff / 2;

                int l = (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d)
                    ? left[i - 1] : 1;

                int r = (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d)
                    ? right[i + 1] : 1;

                curr = Math.max(curr, l + r + 1);
            }

            ans = Math.max(ans, curr);
        }

        return ans;
    }
}
