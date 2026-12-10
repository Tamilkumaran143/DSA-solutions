class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>stack=new Stack<>();
        for(int num:asteroids)
        {
            boolean fou=true;
            while(!stack.isEmpty()&&stack.peek()>0&&num<0)
            {
                if(stack.peek()<Math.abs(num))
                {
                    stack.pop();
                    fou=true;
                }
                else if(stack.peek()==Math.abs(num))
                {
                    stack.pop();
                    fou=false;
                    break;
                }
                else
                {
                    fou=false;
                    break;
                }
            }
            if(fou)
            {
                stack.push(num);
            }
        }
         int[] result = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            result[i] = stack.get(i);
        }

        return result;
    }
}