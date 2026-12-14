class Solution {
    public int singleNumber(int[] nums) {
        // XOR Approach 
        int ans = nums[0];
        for(int i = 1; i < nums.length; i++)
        {
            ans ^= nums[i];
        }
        return ans;
    }
}
// TC : O(N)
// SC : O(1)
