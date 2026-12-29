class Solution {
    public int smallestDivisor(int[] nums, int threshold) {

        int low = 1;
        int high = 0;

        for(int i = 0; i < nums.length; i++) {
            high = Math.max(high, nums[i]);
        }

        int ans = high;

        while(low <= high) {

            int mid = low + (high - low) / 2;

            long sum = 0;

            for(int i = 0; i < nums.length; i++) {
                sum = sum + (nums[i] - 1) / mid + 1;
            }

            if(sum <= threshold) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}