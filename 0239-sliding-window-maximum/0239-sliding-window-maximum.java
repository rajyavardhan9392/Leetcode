class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->nums[b]-nums[a]);
        int res[]=new int[n-k+1];
        int c=0;
        for(int i=0;i<k;i++)
        {
            pq.add(i);
        }
        res[c++]=nums[pq.peek()];
        for(int i=k;i<n;i++)
        {
            if(pq.peek()<=i-k)
                pq.poll();
            pq.add(i);
            while(!pq.isEmpty() && pq.peek()<=i-k)
                pq.poll();
            res[c++]=nums[pq.peek()];
        }
        return res;
    }
}