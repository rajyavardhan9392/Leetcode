class Solution {
    int left(int i,int[] nums,int n)
    {
        int s=0;
        for(int j=i-1;j>=0;j--)
            s=s+nums[j];
        return s;
    }
    int right(int i,int[] nums,int n)
    {
        int s=0;
        for(int j=i+1;j<n;j++)
            s=s+nums[j];
        return s;
    }
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int t1=left(i,nums,n);
            int t2=right(i,nums,n);
            if(t1==t2)
                return i;
        }
        return -1;
    }
}