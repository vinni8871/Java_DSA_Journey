import java.util.Arrays;

class Solution {
    public int specialArray(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        for (int x = 0; x <= n; x++) {

            int start = 0;
            int end = n - 1;

            // Find first element >= x
            while (start <= end) {

                int mid = start + (end - start) / 2;

                if (nums[mid] >= x) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }

            int count = n - start;

            if (count == x) {
                return x;
            }
        }

        return -1;
    }
}