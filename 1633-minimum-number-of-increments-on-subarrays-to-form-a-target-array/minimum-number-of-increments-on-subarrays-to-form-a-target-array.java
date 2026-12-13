class Solution {
    public int minNumberOperations(int[] target) {
        Queue<Integer>q=new LinkedList<>();
        for(int num:target)
        {
            q.add(num);
        }
        int ans=0;
        int pre=0;
        // compare the arr;
        while(!q.isEmpty())
        {
            int cur=q.poll();
            System.out.println(cur);
            if(cur>pre)
            {
                ans+=cur-pre;
            }
            pre=cur;

        }
        return ans;
    }
}