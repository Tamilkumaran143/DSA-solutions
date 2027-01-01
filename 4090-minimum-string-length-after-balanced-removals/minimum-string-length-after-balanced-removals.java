class Solution {
    public int minLengthAfterRemovals(String s) {
        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(!stack.isEmpty()&&s.charAt(i)!=s.charAt(stack.peek()))
            {
                stack.pop();
            }
            else
            {
                stack.push(i);
            }
        }
        return stack.size();
    }
}