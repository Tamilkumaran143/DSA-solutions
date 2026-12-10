class Solution {
    public int[] nextGreaterElements(int[] nums) {
       Stack<Integer>s=new Stack<>();
       int[]arr=new int[nums.length];
       Arrays.fill(arr,-1);
       for(int i=nums.length-1;i>=0;i--)
       {
        s.push(nums[i]);
       }
       for(int i=nums.length-1;i>=0;i--)
       {
        while(!s.isEmpty()&& s.peek()<=nums[i])
        {
            s.pop();
        }
        if(!s.isEmpty())
        {
            arr[i]=s.peek();
        }
        s.push(nums[i]);
       }
       return arr;
    }
}