class Solution {
    public long maximumSumOfHeights(int[] heights) {
        int n=heights.length;
        long[]left=new long [n];
        Stack<Integer>stack=new Stack<>();
        // left
        for(int i=0;i<n;i++)
        {
            while(!stack.isEmpty()&&heights[stack.peek()]>heights[i])
            {
                stack.pop();
            }
            if(stack.isEmpty())
            {
                left[i]=(long)heights[i]*(i+1);
            }
            else
            {
                int j=stack.peek();
                left[i]=left[j]+(long)heights[i]*(i-j);
            }
            stack.push(i);
        }
        stack.clear();

        // right
        long []right=new long[n];
        for(int i=n-1;i>=0;i--)
        {
            while(!stack.isEmpty()&&heights[stack.peek()]>heights[i])
            {
                stack.pop();
            }
            if(stack.isEmpty())
            {
                right[i]=(long)heights[i]*(n-i);
            }
            else
            {
                int j=stack.peek();
                right[i]=right[j]+(long)heights[i]*(j-i);
            }
            stack.push(i);
        }
        long ans=0;
        for(int i=0;i<n;i++)
        {
            long sum=left[i]+right[i]-heights[i];
            ans=Math.max(ans,sum);
        }
        return ans;

    }
}