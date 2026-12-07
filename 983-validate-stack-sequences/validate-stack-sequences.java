class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer>stack=new Stack<>();
        int j=0;
        for(int i=0;i<pushed.length;i++)
        {
            stack.push(i);
            while(!stack.isEmpty()&&pushed[stack.peek()]==popped[j])
            {
                j++;
                stack.pop();
            }
        
        }
        return stack.isEmpty();
    }
}