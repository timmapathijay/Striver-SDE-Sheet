class Solution {
    int maxLength(int arr[]) {
        int ans = 0, prefixSum = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0, -1);
        for(int i = 0; i < arr.length; i++)
        {
           prefixSum += arr[i];
           if(map.containsKey(prefixSum))
           {
               ans = Math.max(ans, i - map.get(prefixSum));
           }
           else
           {
               map.put(prefixSum, i);
           }
        }
        return ans;
    }
}
// TC : O(N) =>> Worst Case : O(N log N)
// SC : O(N)[HashMap]
