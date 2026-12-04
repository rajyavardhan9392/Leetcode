class Solution {
    int sum(int n)
    {
        int s=0;
        while(n>0)
        {
            s=s+n%10;
            n=n/10;
        }
        return s;
    }
    public int minElement(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            nums[i]=sum(nums[i]);
        }
        int m=nums[0];
        for(int i=1;i<n;i++)
        {
            if(nums[i]<m)
                m=nums[i];
        }
        return m;
    }
}