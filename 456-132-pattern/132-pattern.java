class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer>stack=new Stack<>();
        int min=Integer.MIN_VALUE;
        for(int i=nums.length-1;i>=0;i--)
        {
            if(!stack.isEmpty()&& min>nums[i])
            {
                return true;
            }

            while(!stack.isEmpty()&& nums[stack.peek()]<nums[i] )
            {
                min=nums[stack.pop()];
            }
            stack.push(i);

        }
        return false;
    }
}