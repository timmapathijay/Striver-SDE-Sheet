class Solution {
    public static int largest(int[] arr) {
        int largestElement = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > largestElement)
            {
                largestElement = arr[i];
            }
        }
        return largestElement;
    }
}
// TC : O(N)
// SC : O(1)
