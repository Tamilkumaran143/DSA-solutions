class Solution {
    public int calculate(String s) {
        Stack<Integer>stack=new Stack<>();
        int num=0;
        int result=0;
        int sign=1;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch<='9'&&ch>='0')
            {
                num=num*10+(ch-'0');
                // System.out.println(num);
            }
            else if(ch=='+')
            {
                result+=num*sign;
                
                sign=1;
                
                num=0;
            }
            else if(ch=='-')
            {
                result+=num*sign;
                // System.out.println("  "+result);
                sign=-1;
            //    System.out.println(num);
                num=0;
            }
            else if(ch=='(')
            {
                stack.push(result);
                stack.push(sign);
                result=0;
                sign=1;
            }
            else if(ch==')')
            {
                result+=num*sign;
                result*=stack.pop();
                result+=stack.pop();
                num=0;
            }
        }
                    //    System.out.println("       "+num);

        result+=num*sign;
        return result;
    }
}