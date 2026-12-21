class Solution {
    public int[] secondGreaterElement(int[] nums) {

        int []arr=new int[nums.length];
        Arrays.fill(arr,-1);
        Stack<Integer>stack1=new Stack<>();
        Stack<Integer>stack2=new Stack<>();
        for(int i=0;i<nums.length;i++)
        {
            while(!stack2.isEmpty()&&nums[stack2.peek()]<nums[i])
            {
                arr[stack2.pop()]=nums[i];
            }

            Stack<Integer>temp=new Stack<>();
            while(!stack1.isEmpty()&&nums[stack1.peek()]<nums[i])
            {
                temp.push(stack1.pop());
            }

            while(!temp.isEmpty())
            {
                stack2.push(temp.pop());
            }
             stack1.push(i);
             

        }
        return arr;
        
    }
}