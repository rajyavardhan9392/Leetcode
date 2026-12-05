class Solution {
    int min(int a,int b)
    {
        if(a<b)
            return a;
        return b;
    }
    public int maxArea(int[] height) {
        int i=0;
        int j=height.length-1;
        int max=0;
        while(i<j)
        {
            int h=min(height[i],height[j]);
            int w=j-i;
            int area=h*w;
            if(area>max)
                max=area;
            if(height[i]<height[j])
                i++;
            else
                j--;
        }
        return max;
    }
}