class Solution {
    public int longestSubarray(int[] arr, int k) {
       int ans = 0;
       Map<Integer, Integer> map = new HashMap<>();
       map.put(0, -1);
       int prefixSum = 0;
       for(int i = 0; i < arr.length; i++)
       {
           prefixSum += arr[i];
           if(map.containsKey(prefixSum - k))
           {
               ans = Math.max(ans, i - map.get(prefixSum - k));
           }
           // Add only if the map doesn't contains prefix sum 
           if(!map.containsKey(prefixSum))
           {
               map.put(prefixSum, i);
           }
       }
       return ans;
    }
}
// TC : O(N) ==> Worst Case : O(N log N)
// SC : O(N)[HashMap]
