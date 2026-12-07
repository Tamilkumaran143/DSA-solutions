class Solution {
    public boolean isValid(String s) {
        Stack<Character>stack=new Stack<>();
        String ss="abc";
        for(char ch:s.toCharArray())
        {
            stack.push(ch);
            if(stack.size()>=ss.length())
            {
                Boolean found=true;
                for(int i=0;i<ss.length();i++)
                {
                    if(stack.get(stack.size()-ss.length()+i)!=ss.charAt(i))
                    {
                        found=false;
                        break;
                    }
                }
                if(found)
                {
                    for(int i=0;i<ss.length();i++)
                    {
                        stack.pop();
                    }
                }
            }
        }
        return stack.isEmpty();
    }
}