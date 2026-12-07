class Solution {
    public String removeOccurrences(String s, String part) {
        Stack<Character>stack=new Stack<>();
        for(char ch:s.toCharArray())
        {
            stack.push(ch);
            if(stack.size()>=part.length())
            {
                boolean found=true;

                for(int i=0;i<part.length();i++)
                {
                    if(stack.get(stack.size()-part.length()+i)!=part.charAt(i))
                    {
                        found=false;
                        break;
                        
                    }
                }
            
        if(found)
        {
            for(int i=0;i<part.length();i++)
            {
                stack.pop();
            }
        }
            }

        }
        StringBuilder sb=new StringBuilder();
        for(char ch:stack)
        {
            sb.append(ch);
        }
        return sb.toString();
    }
}