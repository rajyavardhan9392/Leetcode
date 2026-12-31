class Solution {
    static void fun(int nums[],int index,ArrayList<Integer> sub,ArrayList<List<Integer>> res){
        if(index==nums.length){
            res.add(new ArrayList<>(sub));
            return;
        }
        sub.add(nums[index]);
        fun(nums,index+1,sub,res);
        sub.remove(sub.size()-1);
        fun(nums,index+1,sub,res);
    }
    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<List<Integer>> res=new ArrayList<>();
        fun(nums,0,new ArrayList<>(),res);
        return res;
    }
}