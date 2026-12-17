class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
        int c=0;
        int s=0;
        for(int i=0;i<k;i++)
        {
            s=s+arr[i];
        }
        if(s/k>=threshold)
            c++;
        for(int i=k;i<n;i++)
        {
            s=s+arr[i]-arr[i-k];
            if(s/k>=threshold)
                c++;
        }
        return c;
    }
}