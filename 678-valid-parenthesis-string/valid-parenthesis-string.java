class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer>num=new Stack<>();
        Stack<Integer>star=new Stack<>();
         
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(')
            {
                num.push(i);
            }
            else if(s.charAt(i)=='*')
            {
                star.push(i);
            }
            else
            {
                if(!num.isEmpty())
                {
                    num.pop();
                }
                else if(!star.isEmpty())
                {
                    star.pop();
                }
                else
                {
                    return false;
                }
            }
        }
        while(!num.isEmpty()&&!star.isEmpty())
        {
            if(num.pop()>star.pop())
            {
                return false;
            }
        }
            
        
        return num.isEmpty();
    }
}