class Solution {
    static void fun(int nums[],List<Integer> sub,List<List<Integer>> res,boolean vis[]){
        if(sub.size()==nums.length){
            res.add(new ArrayList<>(sub));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(vis[i]==true)
                continue;
            sub.add(nums[i]);
            vis[i]=true;
            fun(nums,sub,res,vis);
            sub.remove(sub.size()-1);
            vis[i]=false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        boolean vis[]=new boolean[nums.length];
        fun(nums,new ArrayList<>(),res,vis);
        return res;
    }
}