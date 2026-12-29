class Solution {
    public int findCeil(int[] arr, int x) {
        int ans = -1;
        int low = 0, high = arr.length - 1;
        while(low <= high)
        {
            int mid = low + (high - low)/2;
            if(arr[mid] >= x)
            {
                ans = mid;
                high = mid - 1;
            }
            else
            {
                low = mid + 1;
            }
        }
        return ans;
    }
}
// TC : O(log N)
// SC : O(1)
