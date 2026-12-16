class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0, zeros = -1, count = 0,max = 0;
        for (int right = 0; right < nums.length; right++){
            if (nums[right] == 1)
                count++;
            else
                zeros++;
            while (zeros >= 1){
                if (nums[left] == 1)
                    count--;
                if (nums[left] == 0)
                    zeros--;
                left++;
            }
            max = Math.max(max,count);
        }
        if (zeros == -1)
            return max -1;
        return max;
    }
}