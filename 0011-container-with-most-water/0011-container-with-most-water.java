class Solution {
    public int maxArea(int[] height) {
        int vol = 0,left = 0,right = height.length - 1,max = 0;

        while (left < right){
            vol = Math.min(height[left],height[right]) * (right - left);
            if (max < vol)
                max = vol;
            if (height[left] < height[right])
                left++;
            else
                right--;
        }
        return max;
    }
}