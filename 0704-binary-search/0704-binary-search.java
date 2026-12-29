class Solution {
    static int bin(int nums[],int low,int high,int t){
        int mid=low+(high-low)/2;
        if(low>high)
            return -1;
        if(nums[mid]==t)
            return mid;
        else if(nums[mid]<t)
            return bin(nums,mid+1,high,t);
        else
            return bin(nums,low,mid-1,t);
    } 
    public int search(int[] nums, int target) {
        return bin(nums,0,nums.length-1,target);
    }
}