class Solution {
    public int largestRectangleArea(int[] height) {
        Stack<Integer> stack=new Stack<>();
        int max=0;
        for(int i=0;i<=height.length;i++)
        {
            int cur;
            if(i==height.length)
            {
                cur=0;
            }
            else
            {
                cur=height[i];
            }
            while(!stack.isEmpty()&&height[stack.peek()]>cur)
            {
                int h=height[stack.pop()];
                int w=i;
                if(!stack.isEmpty())
                {
                    w=i-stack.peek()-1;
                }
                max=Math.max(max,w*h);
            }
            stack.push(i);
        }
        return max;
    }
}