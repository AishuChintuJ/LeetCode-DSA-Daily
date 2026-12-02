class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int windowSum = 0;
        int minLength = Integer.MAX_VALUE;
        for(int right = 0; right < nums.length; right++){
            windowSum += nums[right];
             while (windowSum >= target) {


                // Update minimum length
               int windowLength = right - left +1;
               minLength = Math.min(minLength, windowLength);

                // Remove left element
               windowSum = windowSum - nums[left];

                // Move left pointer
                 left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
