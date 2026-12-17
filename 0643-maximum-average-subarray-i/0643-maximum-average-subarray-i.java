class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        double s=0;
        for(int i=0;i<k;i++)
            s=s+nums[i];
        double max=s/k;
        for(int i=k;i<n;i++)
        {
            s=s+nums[i]-nums[i-k];
            if(s/k>max)
                max=s/k;
        }
        return max;
        
    }
}