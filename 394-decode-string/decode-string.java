class Solution {
    public String decodeString(String s) {
         Stack<Integer> s1=new Stack<>();
         Stack<String> s2=new Stack<>();

         StringBuilder sb=new StringBuilder();
         int k=0;
         for(char ch:s.toCharArray())
         {
            if(Character.isDigit(ch))
            {
                k=k*10+(ch-'0');
            }
            else if(ch=='[')
            {
                    s1.push(k);
                    k=0;
                    s2.push(sb.toString());

                    sb=new StringBuilder();

            }
            else if(ch==']')
            {
                int count=s1.pop();
                String pre=s2.pop();

                StringBuilder temp = new StringBuilder();
                 for (int i = 0; i < count; i++)
                 {
                temp.append(sb);
                 }
                 sb = new StringBuilder(pre + temp.toString());

            }
            else
            {
                sb.append(ch);

            }

         }
         return sb.toString();

    }
}