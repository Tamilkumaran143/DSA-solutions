class Solution {
    public int minNumberOperations(int[] target) {
        // Queue<Integer>q=new LinkedList<>();
        // for(int num:target)
        // {
        //     q.add(num);
        // }
        // int ans=0;
        // int pre=0;
        
        // // compare the arr;
        // while(!q.isEmpty())
        // {
        //     int cur=q.poll();
        //     System.out.println(cur);
        //     if(cur>pre)
        //     {
        //         ans+=cur-pre;
        //     }
        //     pre=cur;

        // }
        // return ans;

        //  int ans =target[0];
        // for(int i=1;i<target.length;i++){
        //     if(target[i]>target[i-1]){
        //         ans+=target[i]-target[i-1];
        //     }
        // }
        // return ans;
        Queue<Integer>q=new LinkedList<>();
        int count=0;
        for(int num:target)
        {
            q.add(num);
        }
        int pre=0;
        for(int i=0;i<target.length;i++)
        {
            int cur=q.poll();
            if(cur>pre)
            {
                count+=cur-pre;
            }
            pre=cur;
        }
        return count;



        
    }
}