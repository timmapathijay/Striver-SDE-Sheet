class Solution {
    private static boolean checkIsDistinct(ArrayList<Integer> ans, int value)
    {
        if(ans.size() > 0 && ans.get(ans.size() - 1) == value)
        return false;
        else
        return true;
    }
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = a.length;
        int m = b.length;
        int i = 0, j = 0;
        while(i < n && j < m)
        {
            if(a[i] < b[j])
            {
                if(checkIsDistinct(ans, a[i]))
                {
                    ans.add(a[i]);
                }
                i++;
            }
            else
            {
                if(checkIsDistinct(ans, b[j]))
                {
                    ans.add(b[j]);
                }
                j++;
            }
        }
        // check for left-over elements in either of a[] or b[]
        while(i < n)
        {
            if(checkIsDistinct(ans, a[i]))
            {
                ans.add(a[i]);
            }
            i++;
        }
        
        while(j < m)
        {
            if(checkIsDistinct(ans, b[j]))
            {
                ans.add(b[j]);
            }
            j++;
        }
        return ans;
    }
}
// TC : O(N + M)
// SC : O(1)
