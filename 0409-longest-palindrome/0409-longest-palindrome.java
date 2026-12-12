class Solution {
    // int palindrome(String a,int start,int end)
    // {
    //     int i=start;
    //     int j=end;
    //     while(i<=j)
    //     {
    //         if(a.charAt(i)!=a.charAt(j))
    //             return 0;
    //         i++;
    //         j--;
    //     }
    //     return 1;
    // }
    public int longestPalindrome(String s) {
        // int n=s.length();
        // int max=1;
        // for(int i=0;i<n-1;i++)
        // {
        //     for(int j=i+1;j<n;j++)
        //     {
        //         if(palindrome(s,i,j)==1)
        //         {
        //             int len=j-i;
        //             if(len>max)
        //                 max=len;
        //         }
        //     }
        // }
        // return max;
        int[] freq=new int[128];
        for(int i=0;i<s.length();i++)
            freq[s.charAt(i)]++;
        int count=0;
        boolean odd=false;
        for(int i=0;i<128;i++)
        {
            count=count+(freq[i]/2)*2;
            if(freq[i]%2==1)
                odd=true;
        }
        if(odd)
            count++;
        return count;
    }
}