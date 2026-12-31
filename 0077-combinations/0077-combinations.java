class Solution {
    static void fun(int n,int k,int index,List<Integer> sub,List<List<Integer>> res){
        if(sub.size()==k){
            res.add(new ArrayList<>(sub));
            return;
        }
        for(int i=index;i<=n;i++){
            sub.add(i);
            fun(n,k,i+1,sub,res);
            sub.remove(sub.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res=new ArrayList<>();
        fun(n,k,1,new ArrayList<>(),res);
        return res;
    }
}