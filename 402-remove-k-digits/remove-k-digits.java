class Solution {
    public String removeKdigits(String num, int k) {
         Stack<Character>s=new Stack<>();
         for(int i=0;i<num.length();i++)
         {
            char ch=num.charAt(i);
            while(!s.isEmpty()&&k>0&&s.peek()>ch)
            {
                s.pop();
                k--;
            }
            s.push(ch);
         }
         while(k>0&&!s.isEmpty())//remove remaining k 
         {
            s.pop();
            k--;
         }
         StringBuilder sb=new StringBuilder();
         for(char ch:s)
         {
            sb.append(ch);
         }
         int i=0;
         while(i<sb.length()&& sb.charAt(i)=='0')
         {
            i++;
         }
         String result=sb.substring(i);
         if(i>=sb.length())
         {
            return "0";
         }
         return result;

    }
}