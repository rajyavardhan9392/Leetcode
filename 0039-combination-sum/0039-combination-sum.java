class Solution {
    static int sum(List<Integer> sub){
        int s=0;
        for(int i=0;i<sub.size();i++)
        {
            s=s+sub.get(i);
        }
        return s;
    }
    static void fun(int nums[],int t,int index,List<Integer> sub,List<List<Integer>> res){
        if(nums.length==index && sum(sub)==t && !res.contains(sub)){
            res.add(new ArrayList<>(sub));
            return;
        }
        if(index==nums.length || sum(sub)>t){
            return;
        }
        sub.add(nums[index]);
        fun(nums,t,index,sub,res);
        sub.remove(sub.size()-1);
        fun(nums,t,index+1,sub,res);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(candidates);
        fun(candidates,target,0,new ArrayList<>(),res);
        return res;
    }
}