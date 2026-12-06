class Solution {
    public int getSecondLargest(int[] arr) {
       int largestElement = arr[0], secondLargestElement = -1;
       for(int i = 1; i < arr.length; i++)
       {
           if(arr[i] > largestElement)
           {
               secondLargestElement = largestElement;
               largestElement = arr[i];
           }
           else if(arr[i] != largestElement && arr[i] > secondLargestElement)
           {
               secondLargestElement = arr[i];
           }
       }
       return secondLargestElement;
    }
}
// TC : O(N)
// SC : O(1)
