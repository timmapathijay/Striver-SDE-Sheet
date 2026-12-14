class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int positiveIndex = 0, negativeIndex = 1;
        int ans[] = new int[n];
        for(int i = 0; i < n; i++)
        {
            // negative-value
            if(nums[i] < 0)
            {
                ans[negativeIndex] = nums[i];
                negativeIndex += 2;
            }
            else // positive-value
            {
                ans[positiveIndex] = nums[i];
                positiveIndex += 2;
            }
        }
        return ans;
    }
}
// TC : O(N)
// SC : O(1)
