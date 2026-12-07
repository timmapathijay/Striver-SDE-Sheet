class Solution {
    private void swap(int[] nums, int i, int j)
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int zeroIndex = -1;
        // Find the first zero-index
        for(int i = 0; i < n; i++)
        {
            if(nums[i] == 0)
            {
                zeroIndex = i;
                break;
            }
        }
        if(zeroIndex != -1)
        {
            // Move all zeroes to end by using 2-pointer approach 
            for(int i = zeroIndex + 1; i < n; i++)
            {
                if(nums[i] != 0)
                {
                    swap(nums, i, zeroIndex);
                    zeroIndex++;
                }
            }
        }  
    }
}
// TC : O(N)
// SC : O(1)
