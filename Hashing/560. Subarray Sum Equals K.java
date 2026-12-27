class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0, 1);
        int prefixSum = 0, subarrayCount = 0;
        for(int i = 0; i < nums.length; i++)
        {
            prefixSum += nums[i];
            if(map.containsKey(prefixSum - k))
            {
                subarrayCount += map.get(prefixSum - k);
            }
            map.put(prefixSum, map.getOrDefault(prefixSum , 0) + 1);
        }
        return subarrayCount;
    }
}
// TC : O(N) ==> Java 8 worst case TC O(N log N)
// SC : O(N)[HashMap] 
