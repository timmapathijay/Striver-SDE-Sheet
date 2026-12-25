class Solution {
    private static void reverse(ArrayList<Integer> ans)
    {
        int start = 0, end = ans.size() - 1;
        while(start < end)
        {
            int temp = ans.get(start);
            ans.set(start, ans.get(end));
            ans.set(end, temp);
            start++;
            end--;
        }
    }
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int maxElementAtRight = Integer.MIN_VALUE;
        for(int i = arr.length - 1; i >= 0; i--)
        {
            if(arr[i] >= maxElementAtRight)
            ans.add(arr[i]);
            
            maxElementAtRight = Math.max(maxElementAtRight, arr[i]);
        }
        reverse(ans);
        return ans;
    }
}
// TC : N(To find leaders) + N/2(To reverse)
// SC : O(1)
