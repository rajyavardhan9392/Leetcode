class Solution {
    static void fun(int nums[],int index,List<Integer> sub,List<List<Integer>> res){
        if(index==nums.length){
            // if(res.contains(sub))
            //     return;
            res.add(new ArrayList<>(sub));
            return;
        }
        sub.add(nums[index]);
        fun(nums,index+1,sub,res);
        sub.remove(sub.size()-1);
        while(index<nums.length-1 && nums[index]==nums[index+1])
            index+=1;
        fun(nums,index+1,sub,res);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        fun(nums,0,new ArrayList<>(),res);
        return res;
    }
}