class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1,flag = -1,count = 0;
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            if (nums[i] == 0){
                flag = i;
                count++;
            }
            else{
                prod *= nums[i];
            }
        }
        for (int i = 0; i < nums.length; i++){
            if (flag == -1)
                result[i] = prod / nums[i];
            else if (nums[i] != 0)
                result[i] = 0;
            else if (nums[i] == 0 && count > 1)
                result[i] = 0;
            else if (nums[i] == 0)
                result[i] = prod;
        }
        return result;
    }
}