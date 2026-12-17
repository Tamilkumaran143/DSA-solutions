class Solution {
    public int clumsy(int n) {
        Stack<Integer>stack=new Stack<>();
        stack.push(n);
        int count=0;
        for(int i=n-1;i>=1;i--)
        {
            if(count==0)
            {
                count++;
                stack.push(stack.pop()*i);
            }
            else if(count==1)
            {
                count++;
                stack.push(stack.pop()/i);
            }
            else if(count==2)
            {
                count++;
                stack.push(i);
            }
            else
            {
                stack.push(-i);
                count=0;
            }
        }
        int ans=0;
        for(int num:stack)
        {
            ans+=num;
        }
        return ans;
    }
}