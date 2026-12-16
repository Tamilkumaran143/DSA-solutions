class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        Stack<Integer>stack=new Stack<>();
        int r=nums.length-k;
        for(int num:nums)
        {
            while(!stack.isEmpty()&&num<stack.peek()&&r>0)
            {
                r--;
                stack.pop();
            }
            stack.push(num);
        }
        int []arr=new int[k];
        int i=0;
        for(int num:stack)
        {
            if(k>0)
            {
                arr[i++]=num;
                k--;
            }
        }
        return arr;
    }
}