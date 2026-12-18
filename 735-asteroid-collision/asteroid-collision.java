class Solution {
    public int[] asteroidCollision(int[] num) {
        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<num.length;i++)
        {
            boolean found=true;
            while(!stack.isEmpty()&&num[stack.peek()]>0&&num[i]<0)
            {
                if(num[stack.peek()]<Math.abs(num[i]))
                {
                    stack.pop();
                    found=true;
                }
                else if(num[stack.peek()]==Math.abs(num[i]))
                {
                    stack.pop();
                    found=false;
                    break;
                }
                else
                {
                    found=false;
                    break;

                }
            }
            if(found)
            {
                stack.push(i);
            }
        }
            int []arr=new int[stack.size()];
            int j=0;
            for(int i:stack)
            {
                arr[j++]=num[i];
            }
         return arr;
        
    }
}