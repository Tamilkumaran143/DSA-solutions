class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        char pre=' ';
        for(char ch:s.toCharArray())
        {
            if(Character.isDigit(ch))
            {
                int num=ch-'0';
                char c=(char)(pre+num);
                sb.append(c);
            }
            else
            {
                sb.append(ch);
                pre=ch;
            }
        }
        return sb.toString();
    }
}